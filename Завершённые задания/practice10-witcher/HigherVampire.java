public class HigherVampire extends AbstractMonster implements FlyingMonster, RegeneratingMonster {
    private boolean airborne = true;
    private boolean regenBlocked = false;
    public HigherVampire() { super("Вищий Вампір Детлафф", "Вампіри", 650); }
    @Override public boolean isAirborne() { return airborne; }
    @Override public void knockDownToGround() { airborne = false; }
    @Override public int regenerateHealth() { if (regenBlocked) return 0; hp = Math.min(maxHp, hp + 120); return 120; }
    @Override public void applyMoonDustBomb() { regenBlocked = true; }
    @Override public int calculateMonsterAttack() { return 210; }
    @Override public String getBattleCry() { return "🦇 Детлафф перетворюється на хмару туману!"; }
}
