package com.carenexa.repository;
import com.carenexa.entity.MedicalRecord; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord,UUID> { java.util.List<MedicalRecord> findByPatientIdOrderByCreatedAtDesc(UUID patientId); java.util.List<MedicalRecord> findByDoctorIdOrderByCreatedAtDesc(UUID doctorId); }
