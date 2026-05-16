package com.EduAI.WebDemoEduAI.Repository;

import com.EduAI.WebDemoEduAI.Entity.ChatHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatRepository extends JpaRepository<ChatHistory, Long> {
    List<ChatHistory> findByUserId(Long userId);
    boolean existsByUsername(String username);
}
