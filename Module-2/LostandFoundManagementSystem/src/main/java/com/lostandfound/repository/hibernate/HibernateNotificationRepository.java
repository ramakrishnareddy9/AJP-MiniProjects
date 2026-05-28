package com.lostandfound.repository.hibernate;

import com.lostandfound.model.Notification;
import com.lostandfound.repository.NotificationRepository;
import org.hibernate.SessionFactory;

import java.util.List;

public class HibernateNotificationRepository extends AbstractHibernateRepository implements NotificationRepository {

    public HibernateNotificationRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }

    @Override
    public Notification save(Notification notification) {
        return executeInTransaction(session -> (Notification) session.merge(notification));
    }

    @Override
    public List<Notification> findByRecipientEmail(String email) {
        return executeReadOnly(session -> session.createQuery(
                        "from Notification n where n.recipientEmail = :email order by n.createdAt desc",
                        Notification.class)
                .setParameter("email", email)
                .getResultList());
    }
}
