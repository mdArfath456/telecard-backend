package com.card.TeleCard.SERVICE;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.card.TeleCard.ENTITY.Order;
import com.card.TeleCard.ENTITY.OrderItem;

@Service
public class EmailService {

	private final JavaMailSender mailSender;

	public EmailService(JavaMailSender mailSender) {

		this.mailSender = mailSender;
	}

	// =====================================================
	// SEND CARD FULFILLMENT EMAIL
	// =====================================================

	public void sendCardFulfillmentEmail(Order order) {
    try {
        StringBuilder body = new StringBuilder();
        body.append("Hi ").append(order.getUser().getName()).append(",\n\n");
        body.append("Your order ").append(order.getOrderNumber()).append(" is complete. Card details:\n\n");

        for (OrderItem item : order.getItems()) {
            body.append("- ").append(item.getCardName()).append(" x").append(item.getQuantity()).append("\n");
            body.append(item.getCardDetails()).append("\n\n");
        }

        body.append("Keep these details safe and do not share them with anyone.\n\n");
        body.append("Thanks for shopping with TeleCard.");

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(order.getUser().getEmail());
        message.setSubject("Your TeleCard order " + order.getOrderNumber() + " is ready");
        message.setText(body.toString());

        mailSender.send(message);
    } catch (Exception e) {
        // Don't let a mail failure roll back the order fulfillment.
        System.err.println("Failed to send fulfillment email for order " + order.getOrderNumber() + ": " + e.getMessage());
    }
}
}
