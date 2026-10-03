package com.carenexa.repository;
import com.carenexa.entity.Department; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface DepartmentRepository extends JpaRepository<Department,UUID> { Department findByName(String name); java.util.List<Department> findAllByOrderByNameAsc(); }
