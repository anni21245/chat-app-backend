package com.example.chat_app_backend.controller;


import java.time.LocalDateTime;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.chat_app_backend.config.AppConstant;
import com.example.chat_app_backend.entities.Message;
import com.example.chat_app_backend.entities.Room;
import com.example.chat_app_backend.payload.MessageRequest;
import com.example.chat_app_backend.repositories.RoomRepository;

@Controller
@CrossOrigin(AppConstant.FRONT_END_BASE_URL)
public class ChatController {

    private final RoomRepository roomRepository;

    public ChatController(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // Client sends to: /app/sendMessage/{roomId}
    @MessageMapping("/sendMessage/{roomId}")

    // Server broadcasts to: /topic/room/{roomId}
    @SendTo("/topic/room/{roomId}")
    public Message sendMessage(
            @DestinationVariable String roomId,
            @Payload MessageRequest request
    ) {

        Room room = roomRepository.findByRoomId(roomId);
        if (room == null) {
            throw new RuntimeException("Room not found!");
        }

        Message message = new Message();
        message.setSender(request.getSender());
        message.setContent(request.getContent());
        message.setTimeStamp(LocalDateTime.now());

        // Save message to DB
        room.getMessages().add(message);
        roomRepository.save(room);

        return message; // Sent to /topic/room/{roomId}
    }
}




































/* 
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.chat_app_backend.entities.Message;
import com.example.chat_app_backend.entities.Room;
import com.example.chat_app_backend.repositories.RoomRepository;
import com.example.chat_app_backend.payload.MessageRequest;
import com.example.chat_app_backend.config.AppConstant;
import java.time.LocalDateTime;

@Controller
@CrossOrigin(AppConstant.FRONT_END_BASE_URL)

public class ChatController {

    private final RoomRepository roomRepository;

    public ChatController(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @MessageMapping("/sendMessage/{roomId}")         // Client sends to /app/sendMessage/{roomId}
    @SendTo("/topic/room/{roomId}")                  // Server broadcasts to /topic/room/{roomId}
    public Message sendMessage(@DestinationVariable String roomId, MessageRequest request) {

        Room room = roomRepository.findByRoomId(roomId); // Use roomId from path (not request)
        if (room == null) {
            throw new RuntimeException("Room not found!");
        }

        Message message = new Message();
        message.setSender(request.getSender());
        message.setContent(request.getContent());
        message.setTimeStamp(LocalDateTime.now());

        // Save message to DB
        room.getMessages().add(message);
        roomRepository.save(room);

        return message; // Sent to /topic/room/{roomId}
    }
}*/