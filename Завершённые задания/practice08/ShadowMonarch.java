public class ShadowMonarch extends Hunter {
    private final String[] shadowNames = new String[5];
    private final int[] shadowBonuses = new int[5];
    private int shadowCount = 0;

    public ShadowMonarch(String name, int level, int maxHp, int maxMana, int baseAttack, int defense) {
        super(name, level, maxHp, baseAttack, defense, 'S', maxMana);
    }

    public boolean arise(String shadowName, int bonusAtk) {
        if (mana < 30) { System.out.println("⚠️ Недостатньо мани для некромантії!"); return false; }
        if (shadowCount >= shadowNames.length) { System.out.println("⚠️ Тіньова армія заповнена!"); return false; }
        mana -= 30;
        shadowNames[shadowCount] = shadowName;
        shadowBonuses[shadowCount] = Math.max(0, bonusAtk);
        shadowCount++;
        System.out.println("🌑 «ПОВСТАНЬ! (ARISE!)» Тінь " + shadowName + " приєдналася до легіону!");
        return true;
    }

    public int getTotalShadowBonus() { int total = 0; for (int i = 0; i < shadowCount; i++) total += shadowBonuses[i]; return total; }
    @Override public int performAttack() { return super.performAttack() + getTotalShadowBonus(); }

    public void levelUp() {
        setLevel(getLevel() + 1);
        addMaxHp(150);
        addHunterMana(50);
        addBaseAttack(25);
        System.out.println("[СИСТЕМА: РІВЕНЬ ПІДВИЩЕНО!] Новий рівень: " + getLevel());
    }

    @Override public String toString() {
        StringBuilder result = new StringBuilder("ShadowMonarch{" + super.toString() + "}");
        result.append("\n  👥 Тіньовий Легіон (").append(shadowCount).append("/5): ");
        if (shadowCount == 0) result.append("[порожньо]");
        for (int i = 0; i < shadowCount; i++) result.append(i == 0 ? "" : " | ").append(i + 1).append(". ").append(shadowNames[i]).append(" (+").append(shadowBonuses[i]).append(" ATK)");
        result.append(" | Сумарний бонус тіней: +").append(getTotalShadowBonus()).append(" ATK");
        return result.toString();
    }
}
