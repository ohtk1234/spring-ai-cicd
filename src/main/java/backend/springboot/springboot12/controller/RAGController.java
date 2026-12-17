package backend.springboot.springboot12.controller;

import backend.springboot.springboot12.model.dto.ChatLogDto;
import backend.springboot.springboot12.model.repository.ChatLogRepository;
import backend.springboot.springboot12.service.RAGService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.time.LocalDateTime;

@RestController
public class RAGController {
    private final RAGService service;
    private final ChatLogRepository repository;

    public RAGController(RAGService service, ChatLogRepository repository){
        this.service = service;
        this.repository = repository;
    }

    @GetMapping("/api/chat")
    public String chat(@RequestParam(value="message") String message){
        try{
            String response = service.getResponse(message);

            ChatLogDto log = ChatLogDto.builder().userMessage(message).aiResponse(response).timestamp(LocalDateTime.now()).build();

            repository.save(log);

            return response;
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
