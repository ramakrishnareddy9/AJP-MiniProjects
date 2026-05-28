package com.lostandfound.repository.hibernate;

import com.lostandfound.model.MatchRecord;
import com.lostandfound.model.MatchStatus;
import com.lostandfound.repository.MatchRepository;
import org.hibernate.SessionFactory;
import java.util.List;
import java.util.Optional;

public class HibernateMatchRepository extends AbstractHibernateRepository implements MatchRepository {

    public HibernateMatchRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }

    @Override
    public MatchRecord save(MatchRecord matchRecord) {
        return executeInTransaction(session -> (MatchRecord) session.merge(matchRecord));
    }

    @Override
    public List<MatchRecord> findPendingMatches() {
        return executeInTransaction(session -> 
            session.createQuery(
                "FROM MatchRecord WHERE status = :status ORDER BY createdAt DESC",
                MatchRecord.class
            )
            .setParameter("status", MatchStatus.PENDING)
            .getResultList()
        );
    }

    @Override
    public Optional<MatchRecord> findById(Long id) {
        return executeReadOnly(session -> Optional.ofNullable(session.get(MatchRecord.class, id)));
    }
}
