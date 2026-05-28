package com.lostandfound.service;

import com.lostandfound.model.Notification;

import java.util.List;

public interface NotificationService {
    void notifyUser(String recipientEmail, String message);

    List<Notification> getNotificationsByEmail(String email);
}
