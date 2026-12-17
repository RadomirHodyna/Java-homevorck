public class Hunter extends DungeonEntity {
    private char rank;
    protected int mana;
    protected int maxMana;

    public Hunter(String name, int level, int maxHp, int baseAttack, int defense, char rank, int maxMana) {
        super(name, level, maxHp, baseAttack, defense);
        this.rank = rank;
        this.maxMana = Math.max(0, maxMana);
        this.mana = this.maxMana;
    }

    public int useManaSkill(String skillName, int manaCost, double multiplier) {
        if (mana >= manaCost) { mana -= manaCost; return (int)(performAttack() * multiplier); }
        System.out.println("⚠️ Недостатньо мани для «" + skillName + "»!");
        return performAttack();
    }

    protected void addHunterMana(int amount) { maxMana += amount; mana = maxMana; }
    @Override public String toString() { return "Hunter{" + super.toString() + " | Ранг: [" + rank + "] | MP: " + mana + "/" + maxMana + "}"; }
}
