package com.carenexa.repository;
import com.carenexa.entity.Prescription; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface PrescriptionRepository extends JpaRepository<Prescription,UUID> { java.util.List<Prescription> findByPatientIdOrderByPrescribedDateDesc(UUID patientId); java.util.List<Prescription> findByDoctorIdOrderByPrescribedDateDesc(UUID doctorId); }
