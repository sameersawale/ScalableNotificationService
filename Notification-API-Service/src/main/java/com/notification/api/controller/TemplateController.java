package com.notification.api.controller;

import com.notification.api.model.entity.Template;
import com.notification.api.model.request.TemplateFilterRequest;
import com.notification.api.model.request.TemplateRequest;
import com.notification.api.model.request.UpdateTemplateRequest;
import com.notification.api.model.response.FilterTemplateResponse;
import com.notification.api.model.response.TemplateResponse;
import com.notification.api.service.interfaces.TemplateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/template")
@RequiredArgsConstructor
public class TemplateController {

    private final TemplateService templateService;

    @PostMapping("/")
    public ResponseEntity<TemplateResponse> createTemplate(@Valid @RequestBody TemplateRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(templateService.createTemplate(request));
    }

    @GetMapping
    public ResponseEntity<FilterTemplateResponse> filterTemplate(TemplateFilterRequest request){
        return ResponseEntity.ok(templateService.filterTemplate(request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TemplateResponse> updateTemplate(@PathVariable String id,@RequestBody UpdateTemplateRequest request){
        return ResponseEntity.ok(templateService.updateTemplate(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTemplate(@PathVariable String id){
        templateService.deleteTemplate(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("TEMPLATE DELETED SUCCESSFULLY");
    }

}
