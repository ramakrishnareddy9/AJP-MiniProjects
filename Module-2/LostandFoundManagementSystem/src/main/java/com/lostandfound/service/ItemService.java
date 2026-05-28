package com.lostandfound.service;

import com.lostandfound.dto.ItemReportRequest;
import com.lostandfound.model.ItemType;
import com.lostandfound.model.LostFoundItem;

import java.util.List;

public interface ItemService {
    LostFoundItem reportItem(ItemReportRequest request);

    List<LostFoundItem> searchItems(String query, ItemType itemType);

    List<LostFoundItem> getRecentItems(int limit);

    List<LostFoundItem> getPendingFoundVerification();

    void verifyFoundItem(Long itemId);

    void resolveItem(Long itemId);

    List<LostFoundItem> getResolvedItems();
}
