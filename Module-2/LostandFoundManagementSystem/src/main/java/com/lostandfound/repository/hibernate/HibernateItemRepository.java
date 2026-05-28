package com.lostandfound.repository.hibernate;

import com.lostandfound.model.ItemStatus;
import com.lostandfound.model.ItemType;
import com.lostandfound.model.LostFoundItem;
import com.lostandfound.repository.ItemRepository;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Optional;

public class HibernateItemRepository extends AbstractHibernateRepository implements ItemRepository {

    public HibernateItemRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }

    @Override
    public LostFoundItem save(LostFoundItem item) {
        return executeInTransaction(session -> (LostFoundItem) session.merge(item));
    }

    @Override
    public Optional<LostFoundItem> findById(Long id) {
        return executeReadOnly(session -> Optional.ofNullable(session.get(LostFoundItem.class, id)));
    }

    @Override
    public List<LostFoundItem> findRecent(int limit) {
        return executeReadOnly(session -> session.createQuery(
                        "from LostFoundItem i order by i.reportedAt desc", LostFoundItem.class)
                .setMaxResults(limit)
                .getResultList());
    }

    @Override
    public List<LostFoundItem> searchByDescriptionAndType(String query, ItemType itemType) {
        String normalized = query == null ? "" : query.toLowerCase();
        return executeReadOnly(session -> session.createQuery(
                        "from LostFoundItem i where i.itemType = :type and lower(i.description) like :query order by i.reportedAt desc",
                        LostFoundItem.class)
                .setParameter("type", itemType)
                .setParameter("query", "%" + normalized + "%")
                .getResultList());
    }

    @Override
    public List<LostFoundItem> findOpenByType(ItemType itemType) {
        return executeReadOnly(session -> session.createQuery(
                        "from LostFoundItem i where i.itemType = :type and i.status <> :resolved order by i.reportedAt desc",
                        LostFoundItem.class)
                .setParameter("type", itemType)
                .setParameter("resolved", ItemStatus.RESOLVED)
                .getResultList());
    }

    @Override
    public List<LostFoundItem> findPendingFoundVerification() {
        return executeReadOnly(session -> session.createQuery(
                        "from LostFoundItem i where i.itemType = :foundType and i.verifiedByAdmin = false and i.status = :openStatus order by i.reportedAt desc",
                        LostFoundItem.class)
                .setParameter("foundType", ItemType.FOUND)
                .setParameter("openStatus", ItemStatus.OPEN)
                .getResultList());
    }

    @Override
    public List<LostFoundItem> findResolvedItems() {
        return executeReadOnly(session -> session.createQuery(
                        "from LostFoundItem i where i.status = :resolved order by i.resolvedAt desc",
                        LostFoundItem.class)
                .setParameter("resolved", ItemStatus.RESOLVED)
                .getResultList());
    }
}
