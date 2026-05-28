package com.lostandfound.repository;

import com.lostandfound.model.Notification;

import java.util.List;

public interface NotificationRepository {
    Notification save(Notification notification);

    List<Notification> findByRecipientEmail(String email);
}
