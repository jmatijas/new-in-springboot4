package com.josipmatijas.demo;

public class WhatsAppMessageSender implements MessageSender {

    @Override
    public void sendMessage(String message, String toAddress) {
        System.out.println("""
            --- WhatsAppMessageSender ---
            toAddress: %s
            message: %s
            """.formatted(toAddress, message));
    }
}
