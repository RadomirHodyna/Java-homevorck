public class Asta {
    private String name = "Asta";
    private int hp = 1000;
    private final int maxHp = 1000;
    private int antiMagicEnergy = 0;
    private final int baseAttack = 120;
    private final int defense = 35;
    private boolean isBlackFormActive = false;
    private boolean limitUsed = false;
    private final String[] skills = {"Demon Slayer Sword Strike", "Black Hurricane", "Demon Meteorite", "Black Devil Form"};

    public void showStatus() {
        int filled = hp * 10 / maxHp;
        int energyFilled = antiMagicEnergy / 10;
        System.out.println(name + " | HP [" + buildBar(filled) + "] " + hp + "/" + maxHp);
        System.out.println("Antimagic [" + buildBar(energyFilled) + "] " + antiMagicEnergy + "/100 | Black form: " + (isBlackFormActive ? "ACTIVE" : "inactive"));
    }

    private String buildBar(int filled) {
        String result = "";
        for (int i = 0; i < 10; i++) result += i < filled ? "#" : ".";
        return result;
    }

    public int basicSwordAttack() {
        antiMagicEnergy = Math.min(100, antiMagicEnergy + 20);
        return isBlackFormActive ? baseAttack * 2 : baseAttack;
    }

    public int useSkill(int skillIndex) {
        if (skillIndex < 0 || skillIndex >= skills.length) {
            System.out.println("Invalid skill index.");
            return 0;
        }
        int cost = skillIndex == 0 ? 25 : skillIndex == 1 ? 50 : skillIndex == 2 ? 75 : 100;
        int damage = skillIndex == 0 ? 220 : skillIndex == 1 ? 380 : skillIndex == 2 ? 550 : 0;
        if (antiMagicEnergy < cost) {
            System.out.println("Not enough antimagic energy for " + skills[skillIndex]);
            return 0;
        }
        antiMagicEnergy -= cost;
        if (skillIndex == 3) {
            isBlackFormActive = true;
            hp = Math.min(maxHp, hp + 300);
            System.out.println("Black Devil Form active! HP restored by 300.");
            return 0;
        }
        return isBlackFormActive ? damage * 2 : damage;
    }

    public void takeDamage(int incomingDmg) {
        int realDamage = Math.max(15, incomingDmg - defense);
        hp = Math.max(0, hp - realDamage);
    }

    public void pushLimits() {
        if (!limitUsed && hp > 0 && hp < maxHp * 0.25) {
            limitUsed = true;
            hp = Math.min(maxHp, hp + 150);
            antiMagicEnergy = Math.min(100, antiMagicEnergy + 50);
            System.out.println("My magic is never giving up!");
        }
    }

    public boolean isAlive() { return hp > 0; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getAntiMagicEnergy() { return antiMagicEnergy; }
    public boolean isBlackFormActive() { return isBlackFormActive; }
    public String[] getSkills() { return skills.clone(); }
}
