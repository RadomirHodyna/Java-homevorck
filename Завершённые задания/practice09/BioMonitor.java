public class BioMonitor {
    private int hp;
    private final int maxHp;
    private int humanity;
    private boolean cyberpsychosis;

    public BioMonitor() { hp = 1000; maxHp = 1000; humanity = 100; cyberpsychosis = false; }

    public void reduceHumanity(int cost) {
        humanity -= Math.max(0, cost);
        if (humanity < 0) humanity = 0;
        if (humanity < 20) cyberpsychosis = true;
    }

    public void injectImmunoblockers(int restoreAmount) {
        humanity += Math.max(0, restoreAmount);
        if (humanity > 100) humanity = 100;
        if (humanity >= 20) cyberpsychosis = false;
    }

    public int applyDamage(int rawDamage, int totalArmor) {
        int damage = Math.max(5, rawDamage - totalArmor);
        hp -= damage;
        if (hp < 0) hp = 0;
        return damage;
    }

    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getHumanity() { return humanity; }
    public boolean isCyberpsychosis() { return cyberpsychosis; }

    private String buildBar(int filled) { String result = "["; for (int i = 0; i < 10; i++) result += i < filled ? "█" : "░"; return result + "]"; }
    private String humanBar() { return buildBar(humanity / 10); }
    @Override public String toString() { return "BioMonitor: HP " + buildBar(hp * 10 / maxHp) + " " + hp + "/" + maxHp + " | Humanity: " + humanity + "/100 " + humanBar() + (cyberpsychosis ? " [CYBERPSYCHOSIS]" : " [Stable]"); }
}
