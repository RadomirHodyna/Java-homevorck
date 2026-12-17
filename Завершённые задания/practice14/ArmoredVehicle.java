public class ArmoredVehicle extends Vehicle {
    private final int armorLevel;

    public ArmoredVehicle(String licensePlate, String model, double basePrice, int topSpeed,
                          int durability, boolean wanted, int armorLevel) {
        super(licensePlate, model, basePrice, topSpeed, durability, wanted);
        this.armorLevel = armorLevel < 1 ? 1 : armorLevel > 5 ? 5 : armorLevel;
    }

    public int getArmorLevel() { return armorLevel; }
    @Override public String getVehicleClass() { return "ArmoredVehicle"; }
    @Override public int getEffectiveTopSpeed() { return getTopSpeed(); }
    @Override public double calculateMarketValue() { return getBasePrice() + armorLevel * 45000.0; }
}
