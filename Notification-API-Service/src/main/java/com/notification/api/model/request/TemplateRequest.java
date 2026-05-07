package com.notification.api.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Map;

@Data
public class TemplateRequest {

    @NotBlank(message = "name field is required")
    private String name;

    private String templateVariable;

    @NotBlank(message = "messageTemplate field is required")
    private String messageTemplate;

}
