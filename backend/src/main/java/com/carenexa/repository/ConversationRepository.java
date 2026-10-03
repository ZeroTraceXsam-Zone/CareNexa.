package com.carenexa.repository;
import com.carenexa.entity.Conversation; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface ConversationRepository extends JpaRepository<Conversation,UUID> { java.util.List<Conversation> findByPatientIdOrDoctorId(UUID patientId,UUID doctorId); }
