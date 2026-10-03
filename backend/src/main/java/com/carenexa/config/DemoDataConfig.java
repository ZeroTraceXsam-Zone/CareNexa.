package com.carenexa.config;

import com.carenexa.entity.*;
import com.carenexa.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.*;

@Configuration
public class DemoDataConfig {
 @Bean CommandLineRunner seed(UserRepository users, DepartmentRepository deps, SpecializationRepository specs, DoctorAvailabilityRepository av, PasswordEncoder enc) {
  return args -> {
   if (users.count() > 0) return;
   User admin=new User(); admin.setName("System Administrator"); admin.setEmail("admin@carenexa.local"); admin.setPasswordHash(enc.encode("Admin@123")); admin.setRole(User.Role.ADMIN); users.save(admin);
   Department card=deps.findByName("Cardiology"); Specialization cardi=specs.findByName("Cardiologist");
   User doc=new User(); doc.setName("Dr. Sarah Rahman"); doc.setEmail("doctor@carenexa.local"); doc.setPasswordHash(enc.encode("Doctor@123")); doc.setRole(User.Role.DOCTOR); doc.setDepartment(card); doc.setSpecialization(cardi); doc.setExperienceYears(12); doc.setConsultationFee(1200.0); doc.setQualifications("MBBS, FCPS (Cardiology)"); doc.setBiography("Experienced cardiologist focused on preventive and evidence-based care."); users.save(doc);
   DoctorAvailability a=new DoctorAvailability(); a.setDoctor(doc); a.setDayOfWeek(DayOfWeek.MONDAY); a.setStartTime(LocalTime.of(9,0)); a.setEndTime(LocalTime.of(17,0)); a.setBreakStart(LocalTime.NOON); a.setBreakEnd(LocalTime.of(13,0)); a.setAppointmentDurationMinutes(30); av.save(a);
   User pat=new User(); pat.setName("Amina Chowdhury"); pat.setEmail("patient@carenexa.local"); pat.setPasswordHash(enc.encode("Patient@123")); pat.setRole(User.Role.PATIENT); pat.setPhone("+880 1700 000000"); pat.setBloodGroup("O+"); users.save(pat);
  };
 }
}
