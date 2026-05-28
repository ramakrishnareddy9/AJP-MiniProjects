package com.lostandfound.config;

import com.lostandfound.repository.ItemRepository;
import com.lostandfound.repository.MatchRepository;
import com.lostandfound.repository.NotificationRepository;
import com.lostandfound.repository.hibernate.HibernateItemRepository;
import com.lostandfound.repository.hibernate.HibernateMatchRepository;
import com.lostandfound.repository.hibernate.HibernateNotificationRepository;
import com.lostandfound.service.AdminService;
import com.lostandfound.service.ItemService;
import com.lostandfound.service.MatchingService;
import com.lostandfound.service.NotificationService;
import com.lostandfound.service.impl.AdminServiceImpl;
import com.lostandfound.service.impl.ItemServiceImpl;
import com.lostandfound.service.impl.MatchingServiceImpl;
import com.lostandfound.service.impl.NotificationServiceImpl;
import com.lostandfound.util.HibernateUtil;

public final class ApplicationContext {

    private static final ItemRepository ITEM_REPOSITORY =
            new HibernateItemRepository(HibernateUtil.getSessionFactory());
    private static final NotificationRepository NOTIFICATION_REPOSITORY =
            new HibernateNotificationRepository(HibernateUtil.getSessionFactory());
    private static final MatchRepository MATCH_REPOSITORY =
            new HibernateMatchRepository(HibernateUtil.getSessionFactory());

    private static final NotificationService NOTIFICATION_SERVICE =
            new NotificationServiceImpl(NOTIFICATION_REPOSITORY);
    private static final MatchingService MATCHING_SERVICE =
            new MatchingServiceImpl(ITEM_REPOSITORY, MATCH_REPOSITORY, NOTIFICATION_SERVICE);
    private static final ItemService ITEM_SERVICE =
            new ItemServiceImpl(ITEM_REPOSITORY, MATCHING_SERVICE);
    private static final AdminService ADMIN_SERVICE =
            new AdminServiceImpl(ITEM_SERVICE, MATCH_REPOSITORY);

    private ApplicationContext() {
    }

    public static ItemService itemService() {
        return ITEM_SERVICE;
    }

    public static NotificationService notificationService() {
        return NOTIFICATION_SERVICE;
    }

    public static AdminService adminService() {
        return ADMIN_SERVICE;
    }

    public static MatchingService matchingService() {
        return MATCHING_SERVICE;
    }
}
