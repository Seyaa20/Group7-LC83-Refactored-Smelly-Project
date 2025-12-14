package smellyproject;

public class DatabaseGateway {

    private static final int MOCK_ORDER_COUNT = 42;

    public void insertOrderRecord(
            String customerName,
            double subtotal,
            double discount,
            double tax,
            double total) {

        System.out.println("Inserting order for customer '" + customerName + "' into DB:");
        System.out.println("Subtotal=" + subtotal + ", discount=" + discount + ", tax=" + tax + ", total=" + total);
    }

    public int countOrders() {
        return MOCK_ORDER_COUNT;
    }
}