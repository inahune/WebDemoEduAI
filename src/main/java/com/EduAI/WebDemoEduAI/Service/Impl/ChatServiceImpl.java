package com.EduAI.WebDemoEduAI.Service.Impl;

import com.EduAI.WebDemoEduAI.Entity.ChatHistory;
import com.EduAI.WebDemoEduAI.Entity.User;
import com.EduAI.WebDemoEduAI.Repository.ChatRepository;
import com.EduAI.WebDemoEduAI.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChatServiceImpl {
    @Autowired
    private ChatRepository chatRepository;
    @Autowired
    private UserRepository userRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public String chat(Long userid, String message){
        ChatHistory chat= new ChatHistory();
        User user = userRepository.getReferenceById(userid);
        chat.setUser(user);
        chat.setQuestion(message);
        chatRepository.save(chat);

        String pythonUrl = "http://localhost:5000/ask";

        Map<String, String> request = new HashMap<>();
        request.put("message", message);
        Map reponse = restTemplate.postForObject(pythonUrl, request, Map.class);
        String answer = reponse.get("answer").toString();

        chat.setAnswer(answer);
        chatRepository.save(chat);
        return answer;
    }

    public List<ChatHistory> getHistory(Long userId) {
        return chatRepository.findByUserId(userId);
    }
}
