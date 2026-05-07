package com.notification.api.model.request;

import lombok.Data;

@Data
public class UpdateTemplateRequest {

    private String name;

    private String templateVariable;

    private String messageTemplate;
}
