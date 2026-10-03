package com.carenexa.repository;
import com.carenexa.entity.DoctorAvailability; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface DoctorAvailabilityRepository extends JpaRepository<DoctorAvailability,UUID> { java.util.List<DoctorAvailability> findByDoctorId(UUID doctorId); }
