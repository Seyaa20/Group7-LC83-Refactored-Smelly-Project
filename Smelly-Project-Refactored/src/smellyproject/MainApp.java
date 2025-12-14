package smellyproject;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        System.out.println("=== Smelly Application Starting ===");

        GlobalConfig.init("DEV", "jdbc:mysql://localhost:3306/smellydb");
        System.out.println("Environment: " + GlobalConfig.getEnvironment());
        System.out.println("Database URL: " + GlobalConfig.getDbUrl());

        Customer customer = new Customer(new RegularCustomerType());
        customer.setName("Teresa");
        customer.setEmail("teresa@example.com");

        Scanner scanner = new Scanner(System.in);
        InputReader inputReader = new InputReader(scanner);

        System.out.print("Masukkan nama customer: ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) {
            System.out.println("Halo, " + name + "! Selamat datang di Smelly App.");
            customer.setName(name);
            customer.setEmail(name.toLowerCase().replace(" ", ".") + "@example.com");
        }

        System.out.print("Masukkan harga: ");
        double price = inputReader.readDouble();
        System.out.print("Masukkan quantity: ");
        int qty = inputReader.readInt();

        OrderService service = new OrderService(new DatabaseGateway(), new EmailSender());
        double total = service.processOrder(customer, price, qty, true);

        System.out.println("=== Order Summary (from MainApp) ===");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Total: " + total);
        System.out.println("Loyalty: " + customer.getLoyaltyPoints());

        new AdminUserEntity("RootAdmin").logAudit("MainApp just processed an order");
        new StudentUserEntity("RandomStudent").logAudit("Student used smelly project for demo");

        TaskRegistry registry = new TaskRegistry();
        registry.registerDailyTask("RECALCULATE_REPORTS");
        registry.runAllTasks(new DatabaseGateway());
        
        TechnicalDebtTracker tracker = new TechnicalDebtTracker();

        tracker.registerTechnicalDebt("Long method in MainApp.startApplication");
        tracker.registerTechnicalDebt("Primitive obsession in Customer.typeCode");

        tracker.printOpenDebt();
        tracker.repayOneDebt();

        System.out.println("=== Smelly Application Finished ===");
    }
}