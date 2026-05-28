package com.lostandfound.service;

import com.lostandfound.model.LostFoundItem;
import com.lostandfound.model.MatchRecord;
import java.util.List;

public interface MatchingService {
    void processMatchesForReportedItem(LostFoundItem newItem);
    List<MatchRecord> getPendingMatches();
}
