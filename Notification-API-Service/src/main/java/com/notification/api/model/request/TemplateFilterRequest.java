package com.notification.api.model.request;

import com.notification.api.model.entity.Template;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TemplateFilterRequest extends BaseSearchDto<Template> {

    private String name;


    @Override
    public Class<Template> getEntity() {
        return Template.class;
    }
}
