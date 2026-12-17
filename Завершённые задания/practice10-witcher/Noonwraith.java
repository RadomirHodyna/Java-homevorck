public class Noonwraith extends AbstractMonster implements SpectralPhantom {
    private boolean incorporeal = true;
    public Noonwraith() { super("Полудниця з Білого Саду", "Примари", 300); }
    @Override public boolean isIncorporeal() { return incorporeal; }
    @Override public void bindWithYrdenSign() { incorporeal = false; System.out.println("🟣 Примара Ірден-колом стала матеріальною!"); }
    @Override public void receiveDamage(int dmg) { super.receiveDamage(incorporeal ? dmg / 5 : dmg); }
    @Override public int calculateMonsterAttack() { return 145; }
    @Override public String getBattleCry() { return "👻 Полудниця кричить у безодню!"; }
}
