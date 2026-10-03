package com.carenexa.repository;
import com.carenexa.entity.EmergencyAlert; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface EmergencyAlertRepository extends JpaRepository<EmergencyAlert,UUID> { java.util.List<EmergencyAlert> findTop50ByOrderByCreatedAtDesc(); }
