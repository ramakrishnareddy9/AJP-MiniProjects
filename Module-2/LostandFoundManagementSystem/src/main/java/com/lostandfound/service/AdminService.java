package com.lostandfound.service;

import com.lostandfound.model.LostFoundItem;

import java.util.List;

public interface AdminService {
    List<LostFoundItem> getFoundItemsPendingVerification();

    void verifyFoundItem(Long itemId);

    void resolveItem(Long itemId);

    List<LostFoundItem> getResolvedItems();

    void markItemAsReturned(Long itemId);

    void completeMatch(Long matchId);
}
