package smellyproject;

import java.util.Random;

public class OrderService {

    private final DatabaseGateway gateway;
    private final EmailSender emailSender;

    public OrderService(DatabaseGateway gateway, EmailSender emailSender) {
        this.gateway = gateway;
        this.emailSender = emailSender;
    }

    public double processOrder(Customer customer, double price, int qty, boolean applyLoyalty) {

        double subtotal = price * qty;
        double discount = customer.calculateDiscount(subtotal);

        if (applyLoyalty && customer.getLoyaltyPoints() > 100) {
            discount += 10;
        }

        double tax = subtotal * 0.11;
        double total = subtotal - discount + tax;

        gateway.insertOrderRecord(customer.getName(), subtotal, discount, tax, total);
        emailSender.sendEmail(
                customer.getEmail(),
                "Order Confirmation",
                "Hi " + customer.getName() + ", total order kamu: " + total);

        customer.addLoyalty(new Random().nextInt(20));
        return total;
    }
}