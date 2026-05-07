package com.notification.api.service.interfaces;

import com.notification.api.model.entity.Template;
import com.notification.api.model.request.TemplateFilterRequest;
import com.notification.api.model.request.TemplateRequest;
import com.notification.api.model.request.UpdateTemplateRequest;
import com.notification.api.model.response.FilterTemplateResponse;
import com.notification.api.model.response.TemplateResponse;

public interface TemplateService {

    TemplateResponse createTemplate(TemplateRequest templateRequest);

    FilterTemplateResponse filterTemplate(TemplateFilterRequest request);

    TemplateResponse updateTemplate(String id, UpdateTemplateRequest request);

    void deleteTemplate(String id);

}
