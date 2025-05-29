package com.sean.erpsystem.java_erpsystem.services;



import com.sean.erpsystem.java_erpsystem.dto.request.EmploymentRequestDTO;
import com.sean.erpsystem.java_erpsystem.dto.response.EmploymentResponseDTO;
import com.sean.erpsystem.java_erpsystem.entity.Employment;
import com.sean.erpsystem.java_erpsystem.enums.EmploymentStatus;

import java.util.List;

public interface EmploymentService {
    EmploymentResponseDTO createEmployment(EmploymentRequestDTO employmentRequestDTO);
    EmploymentResponseDTO getEmploymentByEmployeeCode(String employeeCode);
    EmploymentResponseDTO updateEmployment(String employeeCode, EmploymentRequestDTO employmentRequestDTO);
    List<Employment> getActiveEmploymentsForPayroll();
}