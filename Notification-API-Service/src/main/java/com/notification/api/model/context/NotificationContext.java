package com.notification.api.model.context;

public record NotificationContext(String tenantId, boolean ignoreTenantIdInjection) {
}
