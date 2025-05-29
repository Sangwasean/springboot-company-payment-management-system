package com.sean.erpsystem.java_erpsystem.services;



import com.sean.erpsystem.java_erpsystem.dto.request.EmployeeRequestDTO;
import com.sean.erpsystem.java_erpsystem.dto.response.EmployeeResponseDTO;
import java.util.List;

public interface EmployeeService {
    EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeRequestDTO);
    EmployeeResponseDTO getEmployeeByCode(String code);
    List<EmployeeResponseDTO> getAllEmployees();
    EmployeeResponseDTO updateEmployee(String code, EmployeeRequestDTO employeeRequestDTO);
    void deleteEmployee(String code); // Soft delete
    EmployeeResponseDTO getEmployeeByEmail(String email);
}