package smellyproject;

import java.util.ArrayList;
import java.util.List;

public class TaskRegistry {

    private final List<String> tasks = new ArrayList<>();

    public void registerDailyTask(String taskName) {
        tasks.add(taskName);
    }

    public void runAllTasks(DatabaseGateway gateway) {
        System.out.println("Running " + tasks.size() + " tasks using DB URL: " + GlobalConfig.getDbUrl());
        for (String t : tasks) {
            System.out.println("Running task: " + t);
            if ("RECALCULATE_REPORTS".equals(t)) {
                System.out.println("Recalculated reports for " + gateway.countOrders() + " orders.");
            }
        }
    }
}