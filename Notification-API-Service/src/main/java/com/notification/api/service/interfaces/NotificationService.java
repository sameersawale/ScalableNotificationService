package com.notification.api.service.interfaces;

import com.notification.api.model.request.SendNotificationRequest;
import jakarta.validation.Valid;

public interface NotificationService {
    void sendNotification(@Valid SendNotificationRequest request);
}
