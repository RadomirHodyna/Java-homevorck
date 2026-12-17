public class Medkit extends ZoneItem {
    private int usesLeft;
    public Medkit(String id, String name, double weightKg, int usesLeft) {
        super(id, name, weightKg);
        this.usesLeft = Math.max(0, usesLeft);
    }
    public boolean use() { if (usesLeft > 0) { usesLeft--; return true; } return false; }
    public int getUsesLeft() { return usesLeft; }
    @Override public String getItemType() { return "Аптечка"; }
    @Override public boolean isUsable() { return usesLeft > 0; }
}
