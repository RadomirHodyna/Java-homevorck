public class RoyalGriffin extends AbstractMonster implements FlyingMonster {
    private boolean airborne = true;
    public RoyalGriffin() { super("Королівський Грифон", "Гібриди", 400); }
    @Override public boolean isAirborne() { return airborne; }
    @Override public void knockDownToGround() { airborne = false; System.out.println("💨 Ґеральт збиває грифона знакoм ААРД!"); }
    @Override public void receiveDamage(int dmg) { super.receiveDamage(airborne ? dmg / 2 : dmg); }
    @Override public int calculateMonsterAttack() { return 180; }
    @Override public String getBattleCry() { return "Грифон різко пікірує з небес!"; }
}
