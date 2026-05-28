package com.lostandfound.repository;

import com.lostandfound.model.MatchRecord;
import java.util.List;
import java.util.Optional;

public interface MatchRepository {
    MatchRecord save(MatchRecord matchRecord);
    List<MatchRecord> findPendingMatches();
    Optional<MatchRecord> findById(Long id);
}
