package com.andres.java_spring_coding_agent.controller;


import com.andres.java_spring_coding_agent.dto.AgentRequest;
import com.andres.java_spring_coding_agent.dto.AgentResponse;
import com.andres.java_spring_coding_agent.service.GeminiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/agent")
@RequiredArgsConstructor
public class AgentController {

    private final GeminiService geminiService;

    @PostMapping("/ask")
    public AgentResponse ask(@Valid @RequestBody AgentRequest request){
        String answer = geminiService.ask(request.prompt());
        return new AgentResponse(answer);
    }
}
