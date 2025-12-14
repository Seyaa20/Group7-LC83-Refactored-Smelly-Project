package smellyproject;

public class Customer {

    private String name;
    private String email;
    private int loyaltyPoints;
    private CustomerType type;

    public Customer(CustomerType type) {
        this.type = type;
    }

    public double calculateDiscount(double subtotal) {
        return type.calculateDiscount(subtotal);
    }

    public void addLoyalty(int points) {
        loyaltyPoints += points;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getLoyaltyPoints() { return loyaltyPoints; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
}