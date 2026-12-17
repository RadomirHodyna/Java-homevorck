public class CyberMercenary {
    private final String nickname;
    private final int baseAttack;
    private final BioMonitor bioMonitor;
    private final AbstractCyberImplant[] implants;
    private int implantCount;

    public CyberMercenary(String nickname) { this(nickname, 120); }
    public CyberMercenary(String nickname, int baseAttack) {
        this.nickname = nickname;
        this.baseAttack = baseAttack;
        this.bioMonitor = new BioMonitor();
        this.implants = new AbstractCyberImplant[4];
    }

    public boolean installImplant(AbstractCyberImplant implant) {
        if (implant == null) return false;
        for (int i = 0; i < implantCount; i++) {
            if (implants[i].getSlot().equals(implant.getSlot())) {
                System.out.println("❌ Помилка слота: Слот [" + implant.getSlot() + "] вже зайнятий імплантом '" + implants[i].getName() + "'!");
                return false;
            }
        }
        if (implantCount >= implants.length) return false;
        implants[implantCount++] = implant;
        bioMonitor.reduceHumanity(implant.getHumanityCost());
        System.out.println("🔧 Встановлено [" + implant.getSlot() + "]: " + implant.getName() + " (-" + implant.getHumanityCost() + " Людяності -> залишок: " + bioMonitor.getHumanity() + ")");
        return true;
    }

    public int getTotalAttack() { return calculateTotalAttack(); }
    public int getTotalArmor() { return calculateTotalDefense(); }
    public int calculateTotalAttack() {
        int attack = baseAttack;
        for (int i = 0; i < implantCount; i++) attack += implants[i].getAttackBonus();
        if (bioMonitor.isCyberpsychosis()) attack = (int)(attack * 1.5);
        return attack;
    }
    public int calculateTotalDefense() {
        int defense = 0;
        for (int i = 0; i < implantCount; i++) defense += implants[i].getArmorBonus();
        return defense;
    }

    public int takeEnemyDamage(int rawDamage) { return bioMonitor.applyDamage(rawDamage, calculateTotalDefense()); }
    public void triggerOverload() {
        if (bioMonitor.isCyberpsychosis()) {
            int loss = Math.max(1, bioMonitor.getHp() / 10);
            for (int i = 0; i < loss; i++) { } // kept simple: HP is updated below
            // Apply one 10% hit using the monitor's normal damage model.
            bioMonitor.applyDamage(bioMonitor.getHp() / 10, Integer.MAX_VALUE);
        }
    }
    public void selfDamageAfterTurn() { if (bioMonitor.isCyberpsychosis()) bioMonitor.applyDamage((int)(bioMonitor.getHp() * 0.10), 0); }
    public void injectImmunoblockers(int amount) { bioMonitor.injectImmunoblockers(amount); }
    public BioMonitor getBioMonitor() { return bioMonitor; }
    public String getNickname() { return nickname; }

    @Override public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("CyberMercenary{nick='").append(nickname).append("', TotalATK=").append(calculateTotalAttack())
              .append(", TotalDEF=").append(calculateTotalDefense()).append("}\n  ├─ ").append(bioMonitor)
              .append("\n  └─ Встановлений Хром (").append(implantCount).append("/4):");
        for (int i = 0; i < implantCount; i++) result.append("\n       ").append(i + 1).append(". ").append(implants[i]);
        return result.toString();
    }
}
