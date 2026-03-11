package com.josipmatijas.demo.http_service_client;

public record Post(
    Long userId,
    Long id,
    String title,
    String body
) {

}
