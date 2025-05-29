package com.sean.erpsystem.java_erpsystem.repository;


import com.sean.erpsystem.java_erpsystem.entity.Message;
import com.sean.erpsystem.java_erpsystem.enums.MessageSentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByMonthAndYearAndEmailSentStatus(int month, int year, MessageSentStatus status);
}