package com.sean.erpsystem.java_erpsystem.repository;

import com.sean.erpsystem.java_erpsystem.entity.Role;
import com.sean.erpsystem.java_erpsystem.enums.ERole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByName(ERole name);
}