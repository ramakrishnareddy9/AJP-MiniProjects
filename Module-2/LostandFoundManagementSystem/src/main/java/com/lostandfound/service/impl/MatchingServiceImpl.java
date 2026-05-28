package com.lostandfound.service.impl;

import com.lostandfound.model.ItemType;
import com.lostandfound.model.LostFoundItem;
import com.lostandfound.model.MatchRecord;
import com.lostandfound.model.MatchStatus;
import com.lostandfound.repository.ItemRepository;
import com.lostandfound.repository.MatchRepository;
import com.lostandfound.service.MatchingService;
import com.lostandfound.service.NotificationService;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

public class MatchingServiceImpl implements MatchingService {

    private static final double MATCH_THRESHOLD = 0.35;

    private final ItemRepository itemRepository;
    private final MatchRepository matchRepository;
    private final NotificationService notificationService;

    public MatchingServiceImpl(ItemRepository itemRepository,
                               MatchRepository matchRepository,
                               NotificationService notificationService) {
        this.itemRepository = itemRepository;
        this.matchRepository = matchRepository;
        this.notificationService = notificationService;
    }

    @Override
    public void processMatchesForReportedItem(LostFoundItem newItem) {
        if (newItem.getItemType() == ItemType.FOUND && !newItem.isVerifiedByAdmin()) {
            return;
        }

        ItemType targetType = newItem.getItemType() == ItemType.LOST ? ItemType.FOUND : ItemType.LOST;
        List<LostFoundItem> candidateItems = itemRepository.findOpenByType(targetType);

        for (LostFoundItem candidate : candidateItems) {
            if (!candidate.isOpenForMatching()) {
                continue;
            }
            if (candidate.getItemType() == ItemType.FOUND && !candidate.isVerifiedByAdmin()) {
                continue;
            }

            double score = similarityScore(newItem, candidate);
            if (score < MATCH_THRESHOLD) {
                continue;
            }

            LostFoundItem lostItem = newItem.getItemType() == ItemType.LOST ? newItem : candidate;
            LostFoundItem foundItem = newItem.getItemType() == ItemType.FOUND ? newItem : candidate;

            MatchRecord record = new MatchRecord();
            record.setLostItem(lostItem);
            record.setFoundItem(foundItem);
            record.setConfidenceScore(score);
            record.setStatus(MatchStatus.PENDING);
            record.setMeetingNote("Please coordinate through campus admin office for retrieval.");
            record.setCreatedAt(LocalDateTime.now());
            matchRepository.save(record);

            lostItem.markMatched();
            foundItem.markMatched();
            itemRepository.save(lostItem);
            itemRepository.save(foundItem);

            notificationService.notifyUser(
                    lostItem.getReporterEmail(),
                    "Potential match found for your lost item: '" + lostItem.getTitle()
                            + "'. Please contact campus admin with report IDs " + lostItem.getId()
                            + " and " + foundItem.getId() + "."
            );
        }
    }

    @Override
    public List<MatchRecord> getPendingMatches() {
        return matchRepository.findPendingMatches();
    }

    private double similarityScore(LostFoundItem left, LostFoundItem right) {
        Set<String> leftTokens = tokenize(left.getDescription() + " " + left.getTitle());
        Set<String> rightTokens = tokenize(right.getDescription() + " " + right.getTitle());
        if (leftTokens.isEmpty() || rightTokens.isEmpty()) {
            return 0.0;
        }

        Set<String> intersection = new HashSet<>(leftTokens);
        intersection.retainAll(rightTokens);

        Set<String> union = new HashSet<>(leftTokens);
        union.addAll(rightTokens);

        double textScore = (double) intersection.size() / (double) union.size();
        boolean sameLocation = normalize(left.getLocation()).equals(normalize(right.getLocation()));

        return sameLocation ? Math.min(1.0, textScore + 0.2) : textScore;
    }

    private Set<String> tokenize(String value) {
        if (value == null || value.isBlank()) {
            return Set.of();
        }

        return Arrays.stream(normalize(value).split("\\s+"))
                .filter(token -> token.length() > 2)
                .collect(Collectors.toSet());
    }

    private String normalize(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9 ]", " ").trim();
    }
}
