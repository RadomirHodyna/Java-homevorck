import java.util.Scanner;

public class Task5AnimeHeroBattle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Asta asta = new Asta();
        int bossHp = 1200;
        int round = 1;
        System.out.println("================ ⚔️ АРЕНА КОРОЛІВСТВА КОНЮШИНИ ⚔️ =================");
        System.out.println("Бос: Патри (Маг Світла) [HP: 1200 / 1200]");

        while (asta.isAlive() && bossHp > 0) {
            System.out.println("\n--- Раунд " + round + " ---");
            System.out.println("[1] Удар мечем  |  [2] Застосувати суперздібність  |  [3] Захисна стійка  |  [4] Переглянути статус");
            System.out.print("Ваш вибір: ");
            int choice = scanner.hasNextInt() ? scanner.nextInt() : 1;
            if (scanner.hasNextLine())
                scanner.nextLine();

            if (choice == 1) {
                int damage = asta.basicSwordAttack();
                bossHp -= damage;
                if (bossHp < 0) bossHp = 0;
                System.out.println("💥 Аста розсікає простір мечем Демоноборця! Завдано " + damage + " шкоди.");
            } else if (choice == 2) {
                String[] skills = asta.getSkills();
                for (int i = 0; i < skills.length; i++) System.out.println("[" + i + "] " + skills[i]);
                System.out.print("Номер навички: ");
                int skill = scanner.hasNextInt() ? scanner.nextInt() : -1;
                    scanner.nextLine();
                int damage = asta.useSkill(skill);
                bossHp -= damage;
                if (bossHp < 0) bossHp = 0;
                if (damage > 0) System.out.println("💥 Комбо-здібність завдала " + damage + " шкоди.");
            } else if (choice == 3) {
                System.out.println("🛡️ Аста приймає захисну стійку мечем!");
            } else if (choice == 4) {
                asta.showStatus();
                System.out.println("Бос Патри HP: " + bossHp + "/1200");
                continue;
            } else {
                System.out.println("Невірна дія.");
                continue;
            }

            if (bossHp > 0) {
                System.out.println("🔥 Патри атакує «Променями Покарання Світла»!");
                asta.takeDamage(choice == 3 ? 120 : 170);
                System.out.println(choice == 3 ? "🛡️ Захист частково поглинув удар!" : "");
                asta.pushLimits();
                System.out.println("[СТАТУС] Аста: HP " + asta.getHp() + "/1000 | Бос Патри: HP " + bossHp + "/1200");
            }
            round++;
        }
        System.out.println(bossHp == 0 ? "🏆 Аста переміг Патри!" : "💀 Аста упав у бою.");
    }
}
