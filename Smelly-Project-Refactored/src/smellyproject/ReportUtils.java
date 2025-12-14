package smellyproject;

import java.util.List;

public class ReportUtils {

    public static void printCustomerList(List<Customer> customers) {
        System.out.println("=== Customer List Report ===");
        for (Customer c : customers) {
            System.out.println("- " + c.getName() + " (" + c.getEmail() + "), points=" + c.getLoyaltyPoints());
        }
    }
}