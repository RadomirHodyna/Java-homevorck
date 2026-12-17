public class SportsCar extends Vehicle {
    private int turboBonus;

    public SportsCar(String licensePlate, String model, double basePrice, int topSpeed,
                     int durability, boolean wanted, int turboBonus) {
        super(licensePlate, model, basePrice, topSpeed, durability, wanted);
        this.turboBonus = Math.max(0, turboBonus);
    }

    public void installTurboUpgrade(int extraSpeed) { if (extraSpeed > 0) turboBonus += extraSpeed; }
    public int getTurboBonus() { return turboBonus; }
    @Override public String getVehicleClass() { return "SportsCar"; }
    @Override public int getEffectiveTopSpeed() { return getTopSpeed() + turboBonus; }
    @Override public double calculateMarketValue() { return getBasePrice() + turboBonus * 1500.0; }
}
