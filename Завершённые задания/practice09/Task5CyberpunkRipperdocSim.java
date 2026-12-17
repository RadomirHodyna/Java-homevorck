public class Task5CyberpunkRipperdocSim {
    public static void main(String[] args) {
        System.out.println("================ 🦾 CYBERPUNK 2077: КЛІНІКА РІППЕРДОКА 🦾 =================");
        CyberMercenary david = new CyberMercenary("Девід Мартінес", 120);
        System.out.println("Пацієнт: " + david.getNickname() + " | " + david.getBioMonitor());
        david.installImplant(new SandevistanOs());
        david.installImplant(new MantisBlades());
        david.installImplant(new SandevistanOs());
        david.installImplant(new SubdermalTitaniumArmor());
        if (david.getBioMonitor().getHumanity() <= 20) david.getBioMonitor().reduceHumanity(1);
        if (david.getBioMonitor().isCyberpsychosis()) System.out.println("⚠️ [КРИТИЧНЕ ПОПЕРЕДЖЕННЯ]: Людяність впала до " + david.getBioMonitor().getHumanity() + "/100! Стан: КІБЕРПСИХОЗ (Атака x1.5, саморуйнування!)");

        System.out.println("\n[ДОСЬЄ НАЙМАНЦЯ ПЕРЕД БОЄМ]:\n" + david);
        david.injectImmunoblockers(30);
        System.out.println("💉 Введено Імуноблокатор (+30 Людяності). Нейро-стабільність відновлено! Людяність: " + david.getBioMonitor().getHumanity());

        int adamHp = 1000;
        for (int round = 1; round <= 4 && adamHp > 0 && david.getBioMonitor().getHp() > 0; round++) {
            System.out.println("\n--- Раунд " + round + " ---");
            System.out.println(david.getBioMonitor().isCyberpsychosis() ? david.getBioMonitor() : "");
            int damage = david.getTotalAttack();
            adamHp -= damage;
            if (adamHp < 0) adamHp = 0;
            System.out.println("💥 Девід Мартінес завдає " + damage + " шкоди! Адам Смешер втрачає " + damage + " HP! (" + adamHp + "/1000)");
            if (adamHp == 0) break;
            int incoming = 180 - round * 10;
            int taken = david.takeEnemyDamage(incoming);
            System.out.println("🦾 Адам Смешер контратакує! Девід отримує " + taken + " чистої шкоди.");
            david.selfDamageAfterTurn();
            System.out.println(david.getBioMonitor());
        }
        System.out.println(adamHp == 0 ? "🏆 Адама Смешера переможено!" : "⚠️ Бій завершено.");
    }
}
