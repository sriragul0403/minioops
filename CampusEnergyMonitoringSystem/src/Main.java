package src;

import java.util.Scanner;

/**
 * Entry point for Campus Energy Monitoring System.
 * Fully Java-based — no Python or KaggleHub.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EnergyMonitor monitor = new EnergyMonitor();

        System.out.println("===== CAMPUS ENERGY MONITORING SYSTEM =====");
        System.out.println("Aligned with SDG 7 – Affordable and Clean Energy\n");

        // Load dataset
        System.out.print("Enter Kaggle CSV file name (e.g., energy_dataset.csv): ");
        String filePath = sc.nextLine();
        monitor.loadData(filePath);

        // Display stats
        System.out.println("\n===== ENERGY DATA SUMMARY =====");
        System.out.printf("Total Energy Consumption: %.2f kWh%n", monitor.getTotalConsumption());
        System.out.printf("Average Energy Consumption: %.2f kWh%n", monitor.getAverageConsumption());
        System.out.printf("Peak Energy Consumption: %.2f kWh%n", monitor.getPeakConsumption());

        System.out.println("\nTop 5 Highest Energy Usage Records:");
        monitor.getTopRecords(5).forEach(System.out::println);

        System.out.println("\nThank you for using Campus Energy Monitoring System!");
        sc.close();
    }
}
