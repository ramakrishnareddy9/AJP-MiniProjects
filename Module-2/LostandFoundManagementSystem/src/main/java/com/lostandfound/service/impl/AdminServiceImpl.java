package com.lostandfound.service.impl;

import com.lostandfound.model.LostFoundItem;
import com.lostandfound.model.MatchRecord;
import com.lostandfound.model.MatchStatus;
import com.lostandfound.repository.MatchRepository;
import com.lostandfound.service.AdminService;
import com.lostandfound.service.ItemService;

import java.util.List;

public class AdminServiceImpl implements AdminService {

    private final ItemService itemService;
    private final MatchRepository matchRepository;

    public AdminServiceImpl(ItemService itemService, MatchRepository matchRepository) {
        this.itemService = itemService;
        this.matchRepository = matchRepository;
    }

    @Override
    public List<LostFoundItem> getFoundItemsPendingVerification() {
        return itemService.getPendingFoundVerification();
    }

    @Override
    public void verifyFoundItem(Long itemId) {
        itemService.verifyFoundItem(itemId);
    }

    @Override
    public void resolveItem(Long itemId) {
        itemService.resolveItem(itemId);
    }

    @Override
    public List<LostFoundItem> getResolvedItems() {
        return itemService.getResolvedItems();
    }

    @Override
    public void markItemAsReturned(Long itemId) {
        itemService.resolveItem(itemId);
    }

    @Override
    public void completeMatch(Long matchId) {
        MatchRecord match = matchRepository.findById(matchId)
                .orElseThrow(() -> new IllegalArgumentException("Match not found: " + matchId));
        
        // Mark both items as resolved
        itemService.resolveItem(match.getLostItem().getId());
        itemService.resolveItem(match.getFoundItem().getId());
        
        // Update match status to COMPLETED
        match.setStatus(MatchStatus.COMPLETED);
        matchRepository.save(match);
    }
}
