package Demo_WebSocket_config;

import org.springframework.messaging.handler.annotation.*;
import org.springframework.stereotype.Controller;

import Demo_WebSocket_model.Message;

@Controller
public class ChatController {

    @MessageMapping("/chat")          
    @SendTo("/topic/messages")        
    public Message sendMessage(Message message) {
        System.out.println(message.getSender() + " : " + message.getContent());
        return message;
    }
}