package smellyproject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TechnicalDebtTracker {

    private final List<TechnicalDebt> openDebts = new ArrayList<>();
    private final List<TechnicalDebt> repaidDebts = new ArrayList<>();

    public void registerTechnicalDebt(String description) {
        openDebts.add(new TechnicalDebt(description));
    }

    public void printOpenDebt() {
        System.out.println("=== Technical Debt (Open) ===");
        for (TechnicalDebt d : openDebts) {
            System.out.println("- " + d.getDescription());
        }
    }

    public void printRepaidDebt() {
        System.out.println("=== Technical Debt (Repaid) ===");
        for (TechnicalDebt d : repaidDebts) {
            System.out.println("- " + d.getDescription());
        }
    }

    public void repayOneDebt() {
        if (!openDebts.isEmpty()) {
            TechnicalDebt d = openDebts.remove(0);
            System.out.println("Repaying technical debt (in theory): " + d.getDescription());
            repaidDebts.add(d);
        } else {
            System.out.println("No more debt to repay (katanya).");
        }
    }

    public List<TechnicalDebt> getOpenDebts() {
        return Collections.unmodifiableList(openDebts);
    }
}