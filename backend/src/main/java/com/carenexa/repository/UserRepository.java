package com.carenexa.repository;
import com.carenexa.entity.User; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface UserRepository extends JpaRepository<User,UUID> { User findByEmail(String email); java.util.List<User> findByRole(User.Role role); long countByRole(User.Role role); }
