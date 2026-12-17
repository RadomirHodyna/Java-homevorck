public class DungeonEntity {
    private String name;
    private int level;
    protected int hp;
    protected int maxHp;
    protected int baseAttack;
    protected int defense;

    public DungeonEntity(String name, int level, int maxHp, int baseAttack, int defense) {
        this.name = name == null || name.trim().length() == 0 ? "Unknown" : name;
        this.level = Math.max(1, level);
        this.maxHp = Math.max(1, maxHp);
        this.hp = this.maxHp;
        this.baseAttack = Math.max(0, baseAttack);
        this.defense = Math.max(0, defense);
    }

    public String getName() { return name; }
    public int getLevel() { return level; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getBaseAttack() { return baseAttack; }
    public int getDefense() { return defense; }

    public int takeDamage(int rawDamage) { int actual = Math.max(5, rawDamage - defense); hp = Math.max(0, hp - actual); return actual; }
    public int performAttack() { return baseAttack; }
    public boolean isAlive() { return hp > 0; }

    protected String buildHealthBar() {
        int filled = maxHp == 0 ? 0 : hp * 10 / maxHp;
        if (filled < 0) filled = 0;
        if (filled > 10) filled = 10; if (filled < 0) filled = 0; return "[" + buildHealthText(filled) + "]";
    }

    private String buildHealthText(int filled) {
        String result = "";
        for (int i = 0; i < 10; i++) result += i < filled ? "█" : "░";
        return result;
    }

    @Override public String toString() { return "DungeonEntity{name='" + name + "', lvl=" + level + ", HP=" + buildHealthBar() + " " + hp + "/" + maxHp + ", ATK=" + baseAttack + ", DEF=" + defense + "}"; }

    protected void setLevel(int level) { this.level = level; }
    protected void addMaxHp(int amount) { maxHp += amount; hp = maxHp; }
    protected void addMaxMana(int amount) { }
    protected void addBaseAttack(int amount) { baseAttack += amount; }
}
