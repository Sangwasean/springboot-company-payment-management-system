package com.sean.erpsystem.java_erpsystem.repository;


import com.sean.erpsystem.java_erpsystem.entity.Deduction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface DeductionRepository extends JpaRepository<Deduction, String> {
    Optional<Deduction> findByDeductionName(String deductionName);
    boolean existsByDeductionName(String deductionName);
    boolean existsByCode(String code);
}
