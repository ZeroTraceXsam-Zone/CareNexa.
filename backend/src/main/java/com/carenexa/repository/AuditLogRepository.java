package com.carenexa.repository;
import com.carenexa.entity.AuditLog; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface AuditLogRepository extends JpaRepository<AuditLog,UUID> { org.springframework.data.domain.Page<AuditLog> findAll(org.springframework.data.domain.Pageable pageable); }
