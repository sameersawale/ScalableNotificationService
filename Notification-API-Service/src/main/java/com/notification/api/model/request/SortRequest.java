package com.notification.api.model.request;

import lombok.Data;
import org.springframework.data.domain.PageRequest;

import java.util.Optional;

@Data
public class SortRequest {

    private String sortKey;

    private SortType sortType;

}
