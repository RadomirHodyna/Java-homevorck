public class Task5WitcherBestiaryAndMutagenSim {
    public static void main(String[] args) {
        System.out.println("================ 🐺 ВІДЬМАК 3: БЕСТІАРІЙ ТА ПОЛІМОРФНЕ ПОЛЮВАННЯ 🐺 =================");
        WitcherHunter geralt = new WitcherHunter("Школа Вовка", 220, 150);
        System.out.println("Мисливець: Ґеральт із Рівії (" + geralt + ")");

        AbstractMonster[] contracts = {new RoyalGriffin(), new Noonwraith(), new HigherVampire(), new AncientLeshen()};
        for (int i = 0; i < contracts.length; i++) {
            AbstractMonster monster = contracts[i];
            System.out.println("\n--- КОНТРАКТ №" + (i + 1) + ": " + monster + " ---");
            System.out.println(monster.getBattleCry());

            geralt.applyBestiaryTactics(monster);
            int damage = geralt.executeSilverStrike(monster);
            System.out.println("⚔️ [final executeSilverStrike] Срібний удар завдав " + damage + " шкоди! Залишок HP: " + monster.getHp() + "/" + monster.getMaxHp());

            if (monster instanceof RegeneratingMonster && monster.isAlive()) {
                RegeneratingMonster rm = (RegeneratingMonster) monster;
                System.out.println("💣 Регенерацію заблоковано; спроба відновлення = " + rm.regenerateHealth() + " HP.");
            }
            int moreDamage = geralt.executeSilverStrike(monster);
            System.out.println("⚔️ Другий удар завдав " + moreDamage + " шкоди!");
            if (!monster.isAlive()) System.out.println("🏆 Контракт виконано!");
        }
    }
}
