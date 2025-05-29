package com.sean.erpsystem.java_erpsystem.services;


public interface EmailService {
    void sendSimpleMailMessage(String to, String subject, String text);
    void sendHtmlEmail(String to, String subject, String htmlBody);
}
