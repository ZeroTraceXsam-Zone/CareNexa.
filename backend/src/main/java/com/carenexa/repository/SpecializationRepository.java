package com.carenexa.repository;
import com.carenexa.entity.Specialization; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface SpecializationRepository extends JpaRepository<Specialization,UUID> { Specialization findByName(String name); java.util.List<Specialization> findAllByOrderByNameAsc(); }
