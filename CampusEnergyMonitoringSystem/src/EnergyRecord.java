package src;

/**
 * Represents one energy consumption record.
 * Demonstrates encapsulation (private fields, public getters).
 */
public class EnergyRecord {
    private String dateTime;
    private double totalLoad;

    public EnergyRecord(String dateTime, double totalLoad) {
        this.dateTime = dateTime;
        this.totalLoad = totalLoad;
    }

    public String getDateTime() {
        return dateTime;
    }

    public double getTotalLoad() {
        return totalLoad;
    }

    @Override
    public String toString() {
        return String.format("%s | %.2f kWh", dateTime, totalLoad);
    }
}
