package com.carenexa.repository;
import com.carenexa.entity.Notification; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface NotificationRepository extends JpaRepository<Notification,UUID> { java.util.List<Notification> findTop20ByUserIdOrderByCreatedAtDesc(UUID userId); long countByUserIdAndReadFalse(UUID userId); }
