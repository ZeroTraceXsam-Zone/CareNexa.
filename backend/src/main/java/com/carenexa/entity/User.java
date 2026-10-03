package com.carenexa.entity;
import jakarta.persistence.*; import java.time.*; import java.util.UUID;
@Entity @Table(name="users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @Column(nullable=false) private String name;
 @Column(nullable=false,unique=true) private String email;
 @Column(nullable=false) private String passwordHash;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role;
 @Column(nullable=false) private boolean active=true;
 private String phone,address,profilePicture,gender,bloodGroup,emergencyContact,medicalLicense,qualifications,biography;
 private LocalDate dateOfBirth; private Integer experienceYears; private Double consultationFee;
 @ManyToOne(fetch=FetchType.LAZY) private Department department;
 @ManyToOne(fetch=FetchType.LAZY) private Specialization specialization;
 @Column(nullable=false,updatable=false) private Instant createdAt=Instant.now(); private Instant updatedAt=Instant.now();
 public enum Role { ADMIN,DOCTOR,PATIENT }
 @PreUpdate void touch(){updatedAt=Instant.now();}
 public UUID getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String v){passwordHash=v;} public Role getRole(){return role;} public void setRole(Role v){role=v;} public boolean isActive(){return active;} public void setActive(boolean v){active=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;} public String getAddress(){return address;} public void setAddress(String v){address=v;} public String getProfilePicture(){return profilePicture;} public void setProfilePicture(String v){profilePicture=v;} public String getGender(){return gender;} public void setGender(String v){gender=v;} public String getBloodGroup(){return bloodGroup;} public void setBloodGroup(String v){bloodGroup=v;} public String getEmergencyContact(){return emergencyContact;} public void setEmergencyContact(String v){emergencyContact=v;} public String getMedicalLicense(){return medicalLicense;} public void setMedicalLicense(String v){medicalLicense=v;} public String getQualifications(){return qualifications;} public void setQualifications(String v){qualifications=v;} public String getBiography(){return biography;} public void setBiography(String v){biography=v;} public LocalDate getDateOfBirth(){return dateOfBirth;} public void setDateOfBirth(LocalDate v){dateOfBirth=v;} public Integer getExperienceYears(){return experienceYears;} public void setExperienceYears(Integer v){experienceYears=v;} public Double getConsultationFee(){return consultationFee;} public void setConsultationFee(Double v){consultationFee=v;} public Department getDepartment(){return department;} public void setDepartment(Department v){department=v;} public Specialization getSpecialization(){return specialization;} public void setSpecialization(Specialization v){specialization=v;} public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;}
}
