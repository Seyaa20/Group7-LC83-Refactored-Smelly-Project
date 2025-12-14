package smellyproject;

public class VipCustomerType implements CustomerType {
    @Override
    public double calculateDiscount(double subtotal) {
        return subtotal * 0.15;
    }
}