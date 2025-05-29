package com.sean.erpsystem.java_erpsystem.dto.response;



import com.sean.erpsystem.java_erpsystem.enums.MessageSentStatus;
import lombok.Data;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageResponseDTO {
    private Long id;
    private String employeeCode;
    private String messageContent;
    private LocalDateTime sentAt;
    private int month;
    private int year;
    private MessageSentStatus emailSentStatus;
}
