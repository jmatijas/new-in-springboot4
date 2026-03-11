package com.josipmatijas.demo;

public class TwillioMessageSender implements MessageSender {

    @Override
    public void sendMessage(String message, String toAddress) {
        System.out.println("""
            --- TwillioMessageSender ---
            toAddress: %s
            message: %s
            """.formatted(toAddress, message));
    }
}
