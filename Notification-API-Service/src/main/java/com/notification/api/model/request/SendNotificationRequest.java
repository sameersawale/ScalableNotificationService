package com.notification.api.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SendNotificationRequest {

    @NotBlank(message = "templateId is required")
    private String templateId;

    private String dynamicVariable;

    private NotificationType notificationType;


}
