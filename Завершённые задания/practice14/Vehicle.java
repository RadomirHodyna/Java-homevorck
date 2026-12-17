public abstract class Vehicle {
    private final String licensePlate;
    private final String model;
    private final double basePrice;
    private final int topSpeed;
    private int durability;
    private boolean wanted;

    public Vehicle(String licensePlate, String model, double basePrice, int topSpeed, int durability, boolean wanted) {
        this.licensePlate = licensePlate;
        this.model = model;
        this.basePrice = basePrice;
        this.topSpeed = topSpeed;
        this.durability = durability < 0 ? 0 : durability > 100 ? 100 : durability;
        this.wanted = wanted;
    }

    public String getLicensePlate() { return licensePlate; }
    public String getModel() { return model; }
    public double getBasePrice() { return basePrice; }
    public int getTopSpeed() { return topSpeed; }
    public int getDurability() { return durability; }
    public boolean isWanted() { return wanted; }
    public void setDurability(int durability) { this.durability = durability < 0 ? 0 : durability > 100 ? 100 : durability; }
    public void setWanted(boolean wanted) { this.wanted = wanted; }

    public abstract String getVehicleClass();
    public abstract int getEffectiveTopSpeed();
    public abstract double calculateMarketValue();
}
