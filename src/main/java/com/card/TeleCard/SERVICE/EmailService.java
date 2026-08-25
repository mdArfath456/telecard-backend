package com.card.TeleCard.SERVICE;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.card.TeleCard.ENTITY.Order;
import com.card.TeleCard.ENTITY.OrderItem;
import com.resend.Resend;
import com.resend.services.emails.model.CreateEmailOptions;

@Service
public class EmailService {

    private final Resend resend;
    private final String fromAddress;

    public EmailService(
            @Value("${resend.api-key}") String apiKey,
            @Value("${resend.from-address}") String fromAddress) {

        this.resend = new Resend(apiKey);
        this.fromAddress = fromAddress;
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

            CreateEmailOptions params = CreateEmailOptions.builder()
                    .from(fromAddress)
                    .to(order.getUser().getEmail())
                    .subject("Your TeleCard order " + order.getOrderNumber() + " is ready")
                    .html(body.toString())
                    .build();

            resend.emails().send(params);

        } catch (Exception e) {
            System.err.println(
                    "Failed to send fulfillment email for order " + order.getOrderNumber() + ": " + e.getMessage());
        }
    }
}