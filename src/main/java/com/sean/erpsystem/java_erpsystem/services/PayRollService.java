package com.sean.erpsystem.java_erpsystem.services;

import com.sean.erpsystem.java_erpsystem.dto.response.PayslipResponseDTO;
import java.util.List;

public interface PayRollService {
    List<PayslipResponseDTO> generatePayroll(int month, int year);
    List<PayslipResponseDTO> approvePayroll(int month, int year);
    PayslipResponseDTO getPayslipForEmployee(String employeeCode, int month, int year);
    List<PayslipResponseDTO> getAllPayslipsForMonthYear(int month, int year);
    void processAndSendSalaryNotifications(int month, int year);
}