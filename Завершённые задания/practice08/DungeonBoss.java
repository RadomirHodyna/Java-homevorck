public class DungeonBoss extends DungeonEntity {
    private final String bossTitle;
    private boolean enraged;

    public DungeonBoss(String name, String bossTitle, int level, int maxHp, int baseAttack, int defense) {
        super(name, level, maxHp, baseAttack, defense);
        this.bossTitle = bossTitle;
    }

    @Override public int takeDamage(int rawDamage) {
        int actual = super.takeDamage(rawDamage);
        if (hp > 0 && hp <= maxHp * 0.4 && !enraged) {
            enraged = true;
            System.out.println("🔥 БОС ВПАДАЄ У ФАЗУ ЛЮТІ! Атака зросла на 50%!");
        }
        return actual;
    }

    @Override public int performAttack() { return enraged ? (int)(super.performAttack() * 1.5) : super.performAttack(); }
    @Override public String toString() { return "DungeonBoss{" + super.toString() + " | Титул: '" + bossTitle + "', Лють: " + enraged + "}"; }
}
