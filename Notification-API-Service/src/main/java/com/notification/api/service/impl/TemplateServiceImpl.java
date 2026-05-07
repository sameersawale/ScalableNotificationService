package com.notification.api.service.impl;

import com.notification.api.dao.repository.TemplateRepository;
import com.notification.api.exception.ValidationException;
import com.notification.api.model.context.NotificationContextHolder;
import com.notification.api.model.entity.Template;
import com.notification.api.model.request.TemplateFilterRequest;
import com.notification.api.model.request.TemplateRequest;
import com.notification.api.model.request.UpdateTemplateRequest;
import com.notification.api.model.response.FilterTemplateResponse;
import com.notification.api.model.response.TemplateResponse;
import com.notification.api.service.interfaces.TemplateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static com.notification.api.constants.ErrorContext.TEMPLATE_ALREADY_EXISTS_ERROR;
import static com.notification.api.utils.CommonUtils.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class TemplateServiceImpl implements TemplateService {

    private final TemplateRepository templateRepository;

    @Override
    public TemplateResponse createTemplate(TemplateRequest templateRequest) {
        //NotificationContext context=NotificationContextHolder.getContext();

        templateRepository.findByNameIgnoreCaseAndTenantId(templateRequest.getName(), getCurrentTenantId()).ifPresent(
                template -> {
                     throw new ValidationException(TEMPLATE_ALREADY_EXISTS_ERROR, HttpStatus.BAD_REQUEST.value());
                }
        );

        Template template=new Template();
        template.setId(generateUUID().toString());
        template.setTenantId(getCurrentTenantId());
        BeanUtils.copyProperties(templateRequest, template);
        templateRepository.save(template);
        return new TemplateResponse(template);
    }

    @Override
    public FilterTemplateResponse filterTemplate(TemplateFilterRequest request) {
        NotificationContextHolder.ignoreTenantIdInjection();
        Page<Template> templates=templateRepository.findAll(request.buildSearch(), request.buildPageRequest());
        List<TemplateResponse>data=templates.stream().map(TemplateResponse::new).toList();
        return new FilterTemplateResponse(data, templates.hasNext(), templates.getTotalElements());
    }

    @Override
    public TemplateResponse updateTemplate(String id, UpdateTemplateRequest request) {

        Template template=getTemplateForCurrentTenantId(id);
        if (isNotEmpty(request.getName())){
            templateRepository.findByNameIgnoreCaseAndTenantId(request.getName(), getCurrentTenantId())
                    .ifPresent(t->{
                        throw new ValidationException(TEMPLATE_ALREADY_EXISTS_ERROR, HttpStatus.BAD_REQUEST.value());
                    });
            template.setName(request.getName());
        }
        if (isNotEmpty(request.getMessageTemplate())) {
            template.setMessageTemplate(request.getMessageTemplate());
        }
        if (isNotEmpty(request.getTemplateVariable())) {
            template.setTemplateVariable(request.getTemplateVariable());
        }
        templateRepository.save(template);
        return new TemplateResponse(template);
    }

    @Override
    public void deleteTemplate(final String id) {
        getTemplateForCurrentTenantId(id);
        templateRepository.deleteById(id);
    }


    private Template getTemplateForCurrentTenantId(final String id){
        return templateRepository.findByIdAndTenantId(id, getCurrentTenantId())
                .orElseThrow(()->new ValidationException(TEMPLATE_ALREADY_EXISTS_ERROR, HttpStatus.BAD_REQUEST.value()));
    }
}
