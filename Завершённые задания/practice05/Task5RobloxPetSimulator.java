import java.util.Scanner;

public class Task5RobloxPetSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] petNames = {"Dog", "Cat", "Dragon", "Unicorn", "Huge Titanic Cat"};
        int[] petPowers = {15, 25, 120, 350, 2000};
        int[] dropChances = {45, 75, 90, 98, 100};

        String[] inventoryNames = new String[8];
        int[] inventoryPowers = new int[8];
        int petCount = 0;
        int coins = 300;

        System.out.println("======================================================");
        System.out.println("           🐾 ROBLOX: PET SIMULATOR 🐾");
        System.out.println("======================================================");

        boolean playing = true;
        while (playing) {
            System.out.println("Баланс: " + coins + " монет | Вихованців у рюкзаку: " + petCount + "/8");
            System.out.println("1 - Відкрити чарівне яйце (100 монет)");
            System.out.println("2 - Відкрити рюкзак-інвентар");
            System.out.println("3 - Порахувати силу команди");
            System.out.println("4 - Фармити монети (+50..150 монет)");
            System.out.println("0 - Вийти з гри");
            System.out.print("Ваш вибір: ");

            int choice = readChoice(scanner);

            if (choice == 1) {
                if (coins < 100) {
                    System.out.println("Недостатньо монет! Вам потрібно 100 монет.");
                } else if (petCount >= inventoryNames.length) {
                    System.out.println("Рюкзак переповнений! Продайте або видаліть зайвих петів");
                } else {
                    coins -= 100;
                    int roll = (int)(Math.random() * 100) + 1;
                    int petIndex = 0;
                    for (int i = 0; i < dropChances.length; i++) {
                        if (roll <= dropChances[i]) {
                            petIndex = i;
                            break;
                        }
                    }

                    inventoryNames[petCount] = petNames[petIndex];
                    inventoryPowers[petCount] = petPowers[petIndex];
                    petCount++;

                    System.out.println("🥚 Трісь! Яйце розколюється...");
                    if (petIndex == 4) {
                        System.out.println("⭐⭐⭐ НЕЙМОВІРНО! СУПЕР-ДЖЕКПОТ! ⭐⭐⭐");
                    }
                    System.out.println("✨ ВАМ ВИПАВ: " + petNames[petIndex]
                            + "! (Сила: " + petPowers[petIndex] + ")");
                    System.out.println("Вихованця додано в інвентар! Залишок монет: " + coins);
                }
            } else if (choice == 2) {
                if (petCount == 0) {
                    System.out.println("Рюкзак порожній.");
                } else {
                    for (int i = 0; i < petCount; i++) {
                        System.out.println("[Слот " + (i + 1) + "] " + inventoryNames[i]
                                + " (Сила: " + inventoryPowers[i] + ")");
                    }
                }
            } else if (choice == 3) {
                int totalPower = 0;
                int bestIndex = -1;

                for (int i = 0; i < petCount; i++) {
                    totalPower += inventoryPowers[i];
                    if (bestIndex == -1 || inventoryPowers[i] > inventoryPowers[bestIndex]) {
                        bestIndex = i;
                    }
                }

                System.out.println("--- СТАТИСТИКА ВАШОЇ КОМАНДИ ---");
                System.out.println("Кількість вихованців: " + petCount + " шт.");
                System.out.println("Загальна сила команди: " + totalPower + " очок шкоди");
                if (bestIndex >= 0) {
                    System.out.println("🔥 Найсильніший улюбленець: " + inventoryNames[bestIndex]
                            + " (Сила: " + inventoryPowers[bestIndex] + ")");
                } else {
                    System.out.println("🔥 Найсильнішого улюбленця ще немає.");
                }
                System.out.println("======================================================");
            } else if (choice == 4) {
                int foundCoins = (int)(Math.random() * 101) + 50;
                coins += foundCoins;
                System.out.println("Ви розбили монетки та заробили " + foundCoins + " монет!");
            } else if (choice == 0) {
                playing = false;
                System.out.println("Дякуємо за гру!");
            } else {
                System.out.println("Невірний вибір. Введіть число від 0 до 4.");
            }
        }

        scanner.close();
    }

    private static int readChoice(Scanner scanner) {
        if (scanner.hasNextInt()) {
            int choice = scanner.nextInt();
            scanner.nextLine();
            return choice;
        }
        scanner.nextLine();
        return -1;
    }
}
