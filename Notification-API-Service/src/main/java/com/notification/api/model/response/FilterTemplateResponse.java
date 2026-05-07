package com.notification.api.model.response;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class FilterTemplateResponse extends BaseTemplateResponse<TemplateResponse, Long> {

    public FilterTemplateResponse(final List<TemplateResponse> list, final boolean hasMoreElement,
                                  final Long totalCount){
        setData(list);
        setTotalCount(totalCount);
        setHasMoreElement(hasMoreElement);
    }

}
