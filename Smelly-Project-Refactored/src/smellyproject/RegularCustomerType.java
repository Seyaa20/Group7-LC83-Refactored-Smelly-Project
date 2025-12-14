package smellyproject;

public class RegularCustomerType implements CustomerType {
    @Override
    public double calculateDiscount(double subtotal) {
        return subtotal * 0.05;
    }
}