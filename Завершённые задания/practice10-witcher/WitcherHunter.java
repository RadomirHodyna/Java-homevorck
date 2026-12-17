public class WitcherHunter {
    private final String schoolName;
    private final int silverSwordAtk;
    private final int signIntensity;

    public WitcherHunter(String schoolName, int silverSwordAtk, int signIntensity) {
        this.schoolName = schoolName;
        this.silverSwordAtk = silverSwordAtk;
        this.signIntensity = signIntensity;
    }

    public void applyBestiaryTactics(AbstractMonster target) {
        if (target instanceof SpectralPhantom) { SpectralPhantom sp = (SpectralPhantom) target; if (sp.isIncorporeal()) sp.bindWithYrdenSign(); }
        if (target instanceof FlyingMonster) { FlyingMonster fm = (FlyingMonster) target; if (fm.isAirborne()) fm.knockDownToGround(); }
        if (target instanceof RegeneratingMonster) { RegeneratingMonster rm = (RegeneratingMonster) target; rm.applyMoonDustBomb(); }
    }

    public final int executeSilverStrike(AbstractMonster target) {
        applyBestiaryTactics(target);
        int damage = silverSwordAtk + signIntensity / 10;
        target.receiveDamage(damage);
        return damage;
    }

    @Override public String toString() { return "WitcherGeralt{school='" + schoolName + "', silver=" + silverSwordAtk + " ATK, signs=" + signIntensity + "%}"; }
}
