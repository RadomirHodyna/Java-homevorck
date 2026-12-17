public final class AncientLeshen extends AbstractMonster implements RegeneratingMonster {
    private boolean regenBlocked = false;
    public AncientLeshen() { super("Прадавній Лісовик", "Релікти", 850); }
    @Override public int regenerateHealth() { if (regenBlocked) return 0; hp = Math.min(maxHp, hp + 90); return 90; }
    @Override public void applyMoonDustBomb() { regenBlocked = true; }
    @Override public int calculateMonsterAttack() { return 195; }
    @Override public String getBattleCry() { return "🌲 Лісовик пробуджує древні тотеми!"; }
}
