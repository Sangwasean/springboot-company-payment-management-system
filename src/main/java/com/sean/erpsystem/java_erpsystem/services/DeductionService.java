package com.sean.erpsystem.java_erpsystem.services;


import com.sean.erpsystem.java_erpsystem.dto.request.DeductionDTO;
import com.sean.erpsystem.java_erpsystem.entity.Deduction;
import java.util.List;

public interface DeductionService {
    Deduction createDeduction(DeductionDTO deductionDTO);
    Deduction getDeductionByCode(String code);
    Deduction getDeductionByName(String name);
    List<Deduction> getAllDeductions();
    Deduction updateDeduction(String code, DeductionDTO deductionDTO);
    void deleteDeduction(String code);
}
