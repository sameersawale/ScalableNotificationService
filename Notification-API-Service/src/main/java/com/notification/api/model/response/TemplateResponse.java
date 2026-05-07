package com.notification.api.model.response;

import com.notification.api.model.entity.Template;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TemplateResponse {

    private String id;

    private String name;

    public TemplateResponse(final Template template){
        BeanUtils.copyProperties(template, this);
        setId(template.getId().toString());

    }
}
