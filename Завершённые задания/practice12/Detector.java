public class Detector extends ZoneItem {
    private final int batteryPercent;
    public Detector(String id, String name, double weightKg, int batteryPercent) {
        super(id, name, weightKg);
        this.batteryPercent = batteryPercent < 0 ? 0 : batteryPercent > 100 ? 100 : batteryPercent;
    }
    public int getBatteryPercent() { return batteryPercent; }
    @Override public String getItemType() { return "Детектор"; }
    @Override public boolean isUsable() { return batteryPercent > 0; }
}
