package com.lostandfound.service.impl;

import com.lostandfound.dto.ItemReportRequest;
import com.lostandfound.model.ItemStatus;
import com.lostandfound.model.ItemType;
import com.lostandfound.model.LostFoundItem;
import com.lostandfound.repository.ItemRepository;
import com.lostandfound.service.ItemService;
import com.lostandfound.service.MatchingService;

import java.time.LocalDateTime;
import java.util.List;

public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final MatchingService matchingService;

    public ItemServiceImpl(ItemRepository itemRepository, MatchingService matchingService) {
        this.itemRepository = itemRepository;
        this.matchingService = matchingService;
    }

    @Override
    public LostFoundItem reportItem(ItemReportRequest request) {
        validateRequest(request);

        LostFoundItem item = new LostFoundItem();
        item.setTitle(request.getTitle().trim());
        item.setDescription(request.getDescription().trim());
        item.setLocation(request.getLocation().trim());
        item.setItemType(request.getItemType());
        item.setStatus(ItemStatus.OPEN);
        item.setVerifiedByAdmin(request.getItemType() == ItemType.LOST);
        item.setReporterName(request.getReporterName().trim());
        item.setReporterEmail(request.getReporterEmail().trim());
        item.setReporterPhone(request.getReporterPhone().trim());
        item.setReportedAt(LocalDateTime.now());

        LostFoundItem saved = itemRepository.save(item);
        matchingService.processMatchesForReportedItem(saved);
        return saved;
    }

    @Override
    public List<LostFoundItem> searchItems(String query, ItemType itemType) {
        return itemRepository.searchByDescriptionAndType(query, itemType);
    }

    @Override
    public List<LostFoundItem> getRecentItems(int limit) {
        return itemRepository.findRecent(limit);
    }

    @Override
    public List<LostFoundItem> getPendingFoundVerification() {
        return itemRepository.findPendingFoundVerification();
    }

    @Override
    public void verifyFoundItem(Long itemId) {
        LostFoundItem item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Item not found for verification: " + itemId));

        if (item.getItemType() != ItemType.FOUND) {
            throw new IllegalArgumentException("Only found items can be verified by admin");
        }

        item.setVerifiedByAdmin(true);
        itemRepository.save(item);
        matchingService.processMatchesForReportedItem(item);
    }

    @Override
    public void resolveItem(Long itemId) {
        LostFoundItem item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Item not found for resolution: " + itemId));
        item.markResolved(LocalDateTime.now());
        itemRepository.save(item);
    }

    @Override
    public List<LostFoundItem> getResolvedItems() {
        return itemRepository.findResolvedItems();
    }

    private void validateRequest(ItemReportRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Report request cannot be null");
        }
        if (isBlank(request.getTitle()) || isBlank(request.getDescription()) || isBlank(request.getLocation())
                || isBlank(request.getReporterName()) || isBlank(request.getReporterEmail()) || isBlank(request.getReporterPhone())
                || request.getItemType() == null) {
            throw new IllegalArgumentException("All report fields are required");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
