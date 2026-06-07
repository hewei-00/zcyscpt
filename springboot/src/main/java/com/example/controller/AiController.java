package com.example.controller;


import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;

@RestController
@RequestMapping("/chat")
public class AiController {

    @Resource
    private ChatClient chatClient;

    //SSE流式响应接口（GET方式，使用EventSource)
    @GetMapping("/send")
    public SseEmitter sse(@RequestParam String message){
        String systemPrompt = "你是一位专业的中草药专家，请用通俗易懂的语言回答用户问题，并提供药材的产地、功效及注意事项。";
        SseEmitter emitter = new SseEmitter(300000L);

        chatClient.prompt()
                .system(systemPrompt)
                .user(message)
                .stream()
                .content()
                .subscribe(
                        token -> {
                            try{
                                //
                                emitter.send(SseEmitter.event().data(token));
                            } catch (IOException e) {
                                emitter.completeWithError(e);
                            }
                        },
                        emitter::completeWithError,
                        emitter::complete
                );
        return emitter;
    }
}
