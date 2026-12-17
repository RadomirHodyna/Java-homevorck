public class Artifact2 extends ZoneItem {
    private final double radiation;
    private final int protection;

    public Artifact2(String id, String name, double weightKg, double radiation, int protection) {
        super(id, name, weightKg);
        this.radiation = radiation;
        this.protection = protection;
    }

    public double getRadiation() { return radiation; }
    public int getProtection() { return protection; }
    @Override public String getItemType() { return "Артефакт"; }
    @Override public boolean isUsable() { return true; }
}
