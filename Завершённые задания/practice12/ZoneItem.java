import java.util.Objects;

public abstract class ZoneItem {
    private final String id;
    private final String name;
    private final double weightKg;

    public ZoneItem(String id, String name, double weightKg) {
        if (id == null || id.isEmpty()) throw new IllegalArgumentException("ID must not be empty");
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name must not be empty");
        if (weightKg <= 0) throw new IllegalArgumentException("Weight must be positive");
        this.id = id;
        this.name = name;
        this.weightKg = weightKg;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getWeightKg() { return weightKg; }
    public abstract String getItemType();
    public abstract boolean isUsable();

    @Override public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ZoneItem)) return false;
        return id.equals(((ZoneItem) object).id);
    }
    @Override public int hashCode() { return Objects.hash(id); }
}
