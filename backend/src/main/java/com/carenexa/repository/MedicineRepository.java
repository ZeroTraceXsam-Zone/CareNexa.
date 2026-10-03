package com.carenexa.repository;
import com.carenexa.entity.Medicine; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface MedicineRepository extends JpaRepository<Medicine,UUID> { java.util.List<Medicine> findAllByOrderByNameAsc(); Medicine findByName(String name); }
