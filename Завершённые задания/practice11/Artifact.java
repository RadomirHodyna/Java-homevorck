public class Artifact {
    private final String name;
    private final int costKarbovanets;
    private final double radiationLevel;

    public Artifact(String name, int costKarbovanets, double radiationLevel) {
        this.name = name;
        this.costKarbovanets = costKarbovanets;
        this.radiationLevel = radiationLevel;
    }

    public String getName() { return name; }
    public int getCostKarbovanets() { return costKarbovanets; }
    public double getRadiationLevel() { return radiationLevel; }
    public boolean isRadioactiveDud(double maxSafeRadiation) {
        return radiationLevel > maxSafeRadiation || costKarbovanets <= 0;
    }

    @Override public String toString() {
        return "Артефакт: '" + name + "' | Ціна: " + costKarbovanets + " крб | Радіація: " + radiationLevel + " мкЗв/год";
    }
}
