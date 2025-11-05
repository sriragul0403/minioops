package src;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Handles loading and analyzing energy consumption data.
 * Demonstrates abstraction by hiding data processing details.
 */
public class EnergyMonitor {
    private List<EnergyRecord> records = new ArrayList<>();

    // Load Kaggle energy dataset (CSV)
    public void loadData(String csvFilePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            String line;
            boolean header = true;
            while ((line = br.readLine()) != null) {
                if (header) { header = false; continue; } // skip header

                String[] parts = line.split(",");
                if (parts.length < 2) continue;

                String dateTime = parts[0].trim();
                double load = Double.parseDouble(parts[1].trim());

                records.add(new EnergyRecord(dateTime, load));
            }
            System.out.println("✅ Loaded " + records.size() + " records from dataset.");
        } catch (Exception e) {
            System.out.println("❌ Error loading data: " + e.getMessage());
        }
    }

    public double getTotalConsumption() {
        return records.stream().mapToDouble(EnergyRecord::getTotalLoad).sum();
    }

    public double getAverageConsumption() {
        return records.stream().mapToDouble(EnergyRecord::getTotalLoad).average().orElse(0);
    }

    public double getPeakConsumption() {
        return records.stream().mapToDouble(EnergyRecord::getTotalLoad).max().orElse(0);
    }

    public List<EnergyRecord> getTopRecords(int n) {
        return records.stream()
                .sorted((a, b) -> Double.compare(b.getTotalLoad(), a.getTotalLoad()))
                .limit(n)
                .collect(Collectors.toList());
    }
}
