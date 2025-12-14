package smellyproject;

public class InvoicePrinter {

    public void print(Customer customer,
                      double subtotal,
                      double discount,
                      double tax,
                      double total) {

        System.out.println("=== Invoice ===");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount: " + discount);
        System.out.println("Tax: " + tax);
        System.out.println("Total: " + total);
        System.out.println("Loyalty: " + customer.getLoyaltyPoints());
        System.out.println("================");
    }
}