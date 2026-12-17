public class CraftedItem extends GameItem {
    private final int power;
    public CraftedItem(String id, String name, double unitWeight, int power) {
        super(id, name, unitWeight);
        this.power = power;
    }
    public int getPower() { return power; }
    @Override public String getCategory() { return "Спорядження"; }
}
