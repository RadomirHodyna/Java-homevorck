public abstract class GameItem {
    private final String id;
    private final String name;
    private final double unitWeight;

    public GameItem(String id, String name, double unitWeight) {
        if (id == null || id.isEmpty()) throw new IllegalArgumentException("ID must not be empty");
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name must not be empty");
        if (unitWeight <= 0) throw new IllegalArgumentException("Weight must be positive");
        this.id = id;
        this.name = name;
        this.unitWeight = unitWeight;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getUnitWeight() { return unitWeight; }
    public abstract String getCategory();
}
