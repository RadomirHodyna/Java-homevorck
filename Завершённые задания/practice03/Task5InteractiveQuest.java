import java.util.Scanner;

public class Task5InteractiveQuest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("/************************************************************\\");
        System.out.println("|               ПРИГОДА: ВТЕЧА З ТЕМНИЦІ ЧАКЛУНА             |");
        System.out.println("\\************************************************************/");

        System.out.print("Введіть ім'я вашого героя: ");
        String heroName = scanner.nextLine().trim();
        if (heroName.length() == 0) {
            heroName = "Безіменний Герой";
        }

        int heroChoice = readChoice(scanner, 1, 3,
                "Оберіть клас героя (1 - Воїн, 2 - Маг, 3 - Розбійник): ");

        String heroClass;
        int playerHp;
        int strength;
        int mana;
        int agility;

        switch (heroChoice) {
            case 1:
                heroClass = "Воїн";
                playerHp = 120;
                strength = 15;
                mana = 10;
                agility = 8;
                break;
            case 2:
                heroClass = "Маг";
                playerHp = 75;
                strength = 6;
                mana = 50;
                agility = 10;
                break;
            case 3:
                heroClass = "Розбійник";
                playerHp = 90;
                strength = 10;
                mana = 15;
                agility = 18;
                break;
            default:
                heroClass = "Волоцюга";
                playerHp = 60;
                strength = 8;
                mana = 5;
                agility = 8;
                break;
        }

        System.out.println("[Створено персонажа]: " + heroClass + " " + heroName
                + " (HP: " + playerHp + ", MP: " + mana + ", Сила: " + strength
                + ", AGI: " + agility + ")");

        System.out.println("\nВи прокидаєтеся в сирій камері. Перед вами 3 проходи:");
        String direction;
        while (true) {
            System.out.print("Куди ви прямуєте? (північ / схід / захід): ");
            direction = scanner.nextLine().trim().toLowerCase();
            if (direction.equals("північ") || direction.equals("схід") || direction.equals("захід")) {
                break;
            }
            System.out.println("Невірний напрямок. Оберіть: північ, схід або захід.");
        }

        boolean passedObstacle = false;
        String artifact = "немає";

        switch (direction) {
            case "північ":
                System.out.println("Кімната Стародавньої Загадки:");
                System.out.println("Кристал питає: Скільки буде 7 помножити на 6?");
                System.out.print("Ваша відповідь: ");
                int answer = readLineAsInt(scanner);
                boolean isCorrect = answer == 42;
                playerHp = isCorrect ? (playerHp + 20) : (playerHp - 30);

                if (isCorrect) {
                    System.out.println("Правильно! Кристал дарує вам +20 HP.");
                    passedObstacle = true;
                    artifact = "Кристальний Амулет";
                } else {
                    System.out.println("Неправильно! Кристал віднімає 30 HP.");
                }
                break;

            case "схід":
                System.out.println("Ви зайшли до арсеналу вартового. Тут стоїть кована скриня!");
                boolean hasSpellBook = heroClass.equals("Маг");
                boolean canOpen = agility >= 16 || (mana >= 25 && hasSpellBook);

                if (canOpen) {
                    if (agility >= 16) {
                        System.out.println("Успіх! Висока спритність дозволила відкрити складний замок!");
                    } else {
                        System.out.println("Успіх! Завдяки мані та чарівній книзі скриня відчинилася!");
                    }
                    strength += 5;
                    playerHp += 20;
                    artifact = "Легендарний меч або амулет (+5 Сили, +20 HP)";
                    passedObstacle = true;
                } else {
                    System.out.println("Замок занадто складний! Пастка зі стрілами — ви отримуєте 25 HP шкоди.");
                    playerHp -= 25;
                }
                break;

            case "захід":
                System.out.println("Перед вами печера кам'яного голема!");
                System.out.println("1 - Лобова атака");
                System.out.println("2 - Магічний бар'єр");
                System.out.println("3 - Спроба прослизнути повз");
                int tactic = readChoice(scanner, 1, 3, "Оберіть тактику (1-3): ");

                switch (tactic) {
                    case 1:
                        if (strength >= 12) {
                            System.out.println("Могутній удар розбиває голема!");
                            passedObstacle = true;
                            artifact = "Кам'яний талісман";
                        } else {
                            System.out.println("Сили недостатньо — голем відкидає героя назад.");
                            playerHp -= 35;
                        }
                        break;
                    case 2:
                        if (mana >= 30) {
                            System.out.println("Магічний бар'єр поглинає удар голема!");
                            passedObstacle = true;
                            artifact = "Руна Захисту";
                        } else {
                            System.out.println("Мани недостатньо для стійкого бар'єра.");
                            playerHp -= 40;
                        }
                        break;
                    case 3:
                        if (agility >= 16) {
                            System.out.println("Ви непомітно прослизнули повз голема!");
                            passedObstacle = true;
                            artifact = "Тіньова накидка";
                        } else {
                            System.out.println("Шум на кам'яному підлозі видав вас.");
                            playerHp -= 30;
                        }
                        break;
                }
                break;
        }

        if (playerHp <= 0) {
            System.out.println("\nФінал: Кінцівка — Поразка");
            System.out.println("Герой загинув у темряві підземелля...");
        } else if (passedObstacle) {
            System.out.println("\nФінал: Ви знайшли таємний важіль і відкрили головні ворота!");
            System.out.println("🏆 ВІТАЄМО! ВИ УСПІШНО ВИБРАЛИСЯ З ТЕМНИЦІ!");
        } else {
            System.out.println("\nВи вижили, але перешкоду не подолали. Вихід залишився зачиненим.");
        }

        String rank;
        if (playerHp <= 0) {
            rank = "Втрачено";
        } else if (playerHp >= 100) {
            rank = "S — Легенда темниці";
        } else if (playerHp >= 60) {
            rank = "A — Доблесний мандрівник";
        } else {
            rank = "B — Вцілілий";
        }

        System.out.println("\n--- ФІНАЛЬНА СТАТИСТИКА ---");
        System.out.println("Герой: " + heroName + " (" + heroClass + ")");
        System.out.println("Залишок здоров'я: " + playerHp + " HP");
        System.out.println("Фінальна сила: " + strength);
        System.out.println("Здобуті артефакти: " + artifact);
        System.out.println("Фінальний ранг: " + rank);
        System.out.println("\\************************************************************/");

        scanner.close();
    }

    private static int readChoice(Scanner scanner, int min, int max, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                scanner.nextLine();
            }
            System.out.println("Невірний вибір. Введіть число від " + min + " до " + max + ".");
        }
    }

    private static int readLineAsInt(Scanner scanner) {
        while (true) {
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            System.out.println("Введіть ціле число.");
            scanner.nextLine();
        }
    }
}
