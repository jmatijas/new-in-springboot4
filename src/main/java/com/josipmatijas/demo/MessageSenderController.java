package com.josipmatijas.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class MessageSenderController {

    private final MessageSender messageSender;

    @Autowired
    public MessageSenderController(MessageSender messageSender) {
        this.messageSender = messageSender;
    }

    @PostMapping(value = "api/{version}/message-sender", version = "1")
    public String postMessage(@RequestParam String toAddress, @RequestBody String message) {
        messageSender.sendMessage(message, toAddress);
        return "Message sent to: " + toAddress;
    }
}
