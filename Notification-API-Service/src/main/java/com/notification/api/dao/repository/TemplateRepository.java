package com.notification.api.dao.repository;

import com.notification.api.model.entity.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TemplateRepository extends JpaRepository<Template, String> {


    Optional<Template> findByNameIgnoreCaseAndTenantId(String name, String tenantId);

    Optional<Template> findByIdAndTenantId(String id, String tenantId);
}
