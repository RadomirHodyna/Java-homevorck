import java.util.Scanner;

public class Mainss {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть ім'я персонажа: ");
        String heroName = scanner.nextLine().trim();
        if (heroName.length() == 0) {
            heroName = "Артур Світлоносний";
        }

        int strength = (int)(Math.random() * (18 - 8 + 1)) + 8;
        int agility = (int)(Math.random() * (18 - 8 + 1)) + 8;
        int intelligence = (int)(Math.random() * (18 - 8 + 1)) + 8;

        int hp = strength * 10 + agility * 2;
        int mp = intelligence * 15;
        int armor = agility / 2;

        int dice1 = (int)(Math.random() * 6) + 1;
        int dice2 = (int)(Math.random() * 6) + 1;
        int playerAttack = dice1 + dice2 + strength;
        final int MONSTER_ATTACK = 22;
        boolean isPlayerVictory = playerAttack > MONSTER_ATTACK;

        System.out.println("/**************************************************\\");
        System.out.println("|                 ПАСПОРТ ГЕРОЯ RPG                |");
        System.out.println("\\**************************************************/");
        System.out.println("Ім'я персонажа:          " + heroName);
        System.out.println("Клас:                    Лицар");
        System.out.println();
        System.out.println("[ХАРАКТЕРИСТИКИ]");
        System.out.printf("Сила (STR):              %d%n", strength);
        System.out.printf("Спритність (AGI):        %d%n", agility);
        System.out.printf("Інтелект (INT):          %d%n", intelligence);
        System.out.println();
        System.out.println("[ПОХІДНІ АТРИБУТИ]");
        System.out.printf("Очки здоров'я (HP):      %d%n", hp);
        System.out.printf("Очки мани (MP):          %d%n", mp);
        System.out.printf("Клас броні (Armor):      %d%n", armor);
        System.out.println();
        System.out.println("[СИМУЛЯЦІЯ БОЮ]");
        System.out.println("Кидок кубиків гравця:    " + dice1 + " + " + dice2
                + " (бонус сили: +" + strength + ")");
        System.out.println("Загальна атака гравця:   " + playerAttack);
        System.out.println("Сила удару монстра:      " + MONSTER_ATTACK);
        System.out.println("Чи переміг гравець?      " + isPlayerVictory);
        System.out.println("\\**************************************************/");

        scanner.close();
    }
}
