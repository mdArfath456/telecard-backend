package com.card.TeleCard.SERVICE;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.card.TeleCard.ENTITY.Order;
import com.card.TeleCard.ENTITY.OrderItem;

import java.util.List;
import java.util.Map;

@Service
public class EmailService {

    private final WebClient webClient;
    private final String fromEmail;
    private final String fromName;

    public EmailService(
            @Value("${brevo.api-key}") String apiKey,
            @Value("${brevo.from-email}") String fromEmail,
            @Value("${brevo.from-name}") String fromName) {

        this.fromEmail = fromEmail;
        this.fromName = fromName;
        this.webClient = WebClient.builder()
                .baseUrl("https://api.brevo.com/v3")
                .defaultHeader("api-key", apiKey)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    @Async
    public void sendCardFulfillmentEmail(Order order) {
        try {
            StringBuilder body = new StringBuilder();
            body.append("<p>Hi ").append(order.getUser().getName()).append(",</p>");
            body.append("<p>Your order <b>").append(order.getOrderNumber())
                    .append("</b> is complete. Card details:</p>");

            for (OrderItem item : order.getItems()) {
                body.append("<p>- ").append(item.getCardName()).append(" x").append(item.getQuantity()).append("<br>");
                body.append(item.getCardDetails()).append("</p>");
            }

            body.append("<p>Keep these details safe and do not share them with anyone.</p>");
            body.append("<p>Thanks for shopping with TeleCard.</p>");

            Map<String, Object> payload = Map.of(
                    "sender", Map.of("name", fromName, "email", fromEmail),
                    "to", List.of(Map.of("email", order.getUser().getEmail(), "name", order.getUser().getName())),
                    "subject", "Your TeleCard order " + order.getOrderNumber() + " is ready",
                    "htmlContent", body.toString());

            webClient.post()
                    .uri("/smtp/email")
                    .bodyValue(payload)
                    .retrieve()
                    .toBodilessEntity()
                    .block();

        } catch (Exception e) {
            System.err.println(
                    "Failed to send fulfillment email for order " + order.getOrderNumber() + ": " + e.getMessage());
        }
    }
}