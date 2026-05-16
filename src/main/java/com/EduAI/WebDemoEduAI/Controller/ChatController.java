package com.EduAI.WebDemoEduAI.Controller;

import com.EduAI.WebDemoEduAI.Entity.ChatHistory;
import com.EduAI.WebDemoEduAI.Service.Impl.ChatServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private ChatServiceImpl chatService;

    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> req) {

        Long userId = Long.parseLong(req.get("userId"));
        String message = req.get("message");

        String answer = chatService.chat(userId, message);

        return Map.of("answer", answer);
    }

    @GetMapping("/history")
    public List<ChatHistory> history(@RequestParam Long userId) {
        return chatService.getHistory(userId);
    }
}
