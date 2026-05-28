package com.lostandfound.repository;

import com.lostandfound.model.ItemType;
import com.lostandfound.model.LostFoundItem;

import java.util.List;
import java.util.Optional;

public interface ItemRepository {
    LostFoundItem save(LostFoundItem item);

    Optional<LostFoundItem> findById(Long id);

    List<LostFoundItem> findRecent(int limit);

    List<LostFoundItem> searchByDescriptionAndType(String query, ItemType itemType);

    List<LostFoundItem> findOpenByType(ItemType itemType);

    List<LostFoundItem> findPendingFoundVerification();

    List<LostFoundItem> findResolvedItems();
}
