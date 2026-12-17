public abstract class AbstractMonster {
    private final String name;
    private final String bestiaryCategory;
    protected int hp;
    protected final int maxHp;

    public AbstractMonster(String name, String bestiaryCategory, int maxHp) {
        this.name = name;
        this.bestiaryCategory = bestiaryCategory;
        this.maxHp = Math.max(1, maxHp);
        this.hp = this.maxHp;
    }

    public abstract int calculateMonsterAttack();
    public abstract String getBattleCry();
    public final boolean isAlive() { return hp > 0; }

    public void receiveDamage(int dmg) { hp = Math.max(0, hp - Math.max(0, dmg)); }
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }

    @Override public String toString() {
        int filled = hp * 10 / maxHp;
        String bar = ""; for (int i = 0; i < 10; i++) bar += i < filled ? "█" : "░"; return name + " [" + bestiaryCategory + " | HP: " + hp + "/" + maxHp + " | " + bar + "]";
    }
}
