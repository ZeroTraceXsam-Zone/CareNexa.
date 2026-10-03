package com.carenexa.entity; import jakarta.persistence.*; import java.util.UUID;
@Entity @Table(name="specializations") public class Specialization { @Id @GeneratedValue(strategy=GenerationType.UUID) UUID id; @Column(nullable=false,unique=true) String name; public UUID getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;} }
