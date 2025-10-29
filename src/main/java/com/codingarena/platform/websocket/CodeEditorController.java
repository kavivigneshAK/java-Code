package com.codingarena.platform.websocket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class CodeEditorController {

    // SimpMessagingTemplate is used to send messages to specific destinations
    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    /**
     * Handles incoming messages from the client to /app/code.send/{problemId}
     * and broadcasts them to all subscribers of /topic/code.public/{problemId}.
     * * @param problemId The unique ID of the collaboration session (coding problem).
     * @param codeDelta The actual code change (could be a full text update or a small delta).
     */
    @MessageMapping("/code.send/{problemId}")
    public void handleCodeUpdate(@DestinationVariable String problemId, @Payload String codeDelta) {
        // Log the received update (optional)
        System.out.println("Received update for problem " + problemId + ": " + codeDelta.substring(0, Math.min(codeDelta.length(), 50)) + "...");

        // Broadcast the message immediately to all users subscribed to this session
        messagingTemplate.convertAndSend("/topic/code.public/" + problemId, codeDelta);
    }
}