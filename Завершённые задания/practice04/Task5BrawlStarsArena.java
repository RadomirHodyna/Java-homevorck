import java.util.Scanner;

public class Task5BrawlStarsArena {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("======================================================");
        System.out.println("           ⭐ BRAWL STARS: BOSS FIGHT ⭐");
        System.out.println("======================================================");
        System.out.println("Оберіть свого бійця:");
        System.out.println("1. Шеллі (Shelly)     - HP: 4000 | Атака: 1200 | Супер: 2800");
        System.out.println("2. Кольт (Colt)       - HP: 3000 | Атака: 1600 | Супер: 3600");
        System.out.println("3. Ель Прімо (Primo)  - HP: 6000 | Атака: 1100 | Супер: 2200");

        int brawlerChoice = readChoice(scanner, 1, 3, "Ваш вибір (1-3): ");

        String brawlerName;
        int playerHp;
        int maxPlayerHp;
        int baseAttack;
        int superAttack;

        if (brawlerChoice == 1) {
            brawlerName = "Шеллі";
            playerHp = 4000;
            baseAttack = 1200;
            superAttack = 2800;
        } else if (brawlerChoice == 2) {
            brawlerName = "Кольт";
            playerHp = 3000;
            baseAttack = 1600;
            superAttack = 3600;
        } else {
            brawlerName = "Ель Прімо";
            playerHp = 6000;
            baseAttack = 1100;
            superAttack = 2200;
        }
        maxPlayerHp = playerHp;

        int bossHp = 10000;
        int bossMaxHp = 10000;
        int ammo = 3;
        int superCharge = 0;
        int powerCubes = 0;
        int round = 0;

        boolean bossStunned = false;
        boolean shellyKnockback = false;

        while (playerHp > 0 && bossHp > 0) {
            round++;
            if (ammo < 3) {
                ammo++;
            }

            System.out.println("\n-------------------- РАУНД " + round + " --------------------");
            printPlayerStatus(brawlerName, playerHp, maxPlayerHp, ammo, superCharge);
            printBossStatus(bossHp, bossMaxHp);
            System.out.println("Куби підсилення: " + powerCubes + " шт." +
                    (powerCubes > 0 ? " (+" + (powerCubes * 15) + "% до атаки)" : ""));

            System.out.println("\nОберіть дію:");
            System.out.println("1 - Базова атака (-1 набій)");
            System.out.println("2 - СУПЕР АТАКА");
            System.out.println("3 - Захисний маневр (відновлення набоїв та +15% HP)");
            System.out.println("4 - Ризик: пошук Енергетичного куба (Power Cube)");

            int action = readChoice(scanner, 1, 4, "Ваш хід: ");

            if (action == 1) {
                if (ammo > 0) {
                    ammo--;
                    int damage = applyCubeBoost(baseAttack, powerCubes);
                    bossHp -= damage;
                    if (bossHp < 0) bossHp = 0;
                    superCharge += 35;
                    if (superCharge > 100) superCharge = 100;
                    System.out.println("💥 " + brawlerName + " завдає базову атаку! Знищено " + damage + " HP!");
                } else {
                    System.out.println("Набоїв немає — хід втрачено через перезарядку!");
                }
            } else if (action == 2) {
                if (superCharge >= 100) {
                    int damage = applyCubeBoost(superAttack, powerCubes);
                    bossHp -= damage;
                    if (bossHp < 0) bossHp = 0;
                    superCharge = 0;
                    System.out.println("💣 СУПЕР-АТАКА! " + brawlerName + " завдає " + damage + " шкоди!");

                    if (brawlerChoice == 1) {
                        shellyKnockback = true;
                        System.out.println("Боса відкинуто — його наступна атака ослаблена!");
                    } else if (brawlerChoice == 3) {
                        bossStunned = true;
                        System.out.println("Бос оглушений і пропустить наступний хід!");
                    }
                } else {
                    System.out.println("Супер ще не готовий! Поточний заряд: " + superCharge + "%");
                }
            } else if (action == 3) {
                ammo += 2;
                if (ammo > 3) ammo = 3;
                int heal = (int)(maxPlayerHp * 0.15);
                playerHp += heal;
                if (playerHp > maxPlayerHp) playerHp = maxPlayerHp;
                System.out.println("🛡 Захисний маневр! Набої відновлено до " + ammo
                        + "/3; здоров'я +" + heal + ".");
            } else {
                if (Math.random() < 0.6) {
                    powerCubes++;
                    System.out.println("🔋 Ви знайшли Енергетичний куб! Сила атак +15%!");
                } else {
                    System.out.println("Куба не виявлено — арена порожня.");
                }
            }

            if (bossHp > 0) {
                if (bossStunned) {
                    System.out.println("🤖 Бос оглушений — він пропускає хід!");
                    bossStunned = false;
                } else {
                    int bossDamage = getBossDamage(bossHp, bossMaxHp);
                    if (shellyKnockback) {
                        bossDamage = (int)(bossDamage * 0.5);
                        shellyKnockback = false;
                        System.out.println("Відкидання зменшує наступний удар боса наполовину!");
                    }

                    System.out.println("🤖 Хід Боса:");
                    if (Math.random() < 0.15) {
                        System.out.println("Ухилення кувирком — " + brawlerName + " не отримує шкоди!");
                    } else {
                        playerHp -= bossDamage;
                        if (playerHp < 0) playerHp = 0;
                        System.out.println("Робо-Бос завдає удару механічним кулаком! "
                                + brawlerName + " отримує " + bossDamage + " шкоди!");
                    }
                }
            }
        }

        if (bossHp <= 0) {
            System.out.println("======================================================");
            System.out.println("🏆 ПЕРЕМОГА! РОБО-БОСА ЗНИЩЕНО!");
            System.out.println("Раундів зіграно: " + round);
            System.out.println("Зібрано Power Cubes: " + powerCubes + " шт.");
            System.out.println("Нагорода: +10 Трофеїв 🏆, 100 Starr Drops! Ви - Зірковий Гравець!");
            System.out.println("======================================================");
        } else {
            System.out.println("СЕЙФ ЗРУЙНОВАНО! Робо-Бос переміг.");
            if (brawlerChoice != 3) {
                System.out.println("Спроба взяти витривалішого бійця — Ель Прімо може допомогти вижити!");
            }
        }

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

    private static int applyCubeBoost(int damage, int powerCubes) {
        return (int)(damage * (1.0 + powerCubes * 0.15));
    }

    private static int getBossDamage(int currentHp, int maxHp) {
        int damage = 700;
        double hpPercent = (double) currentHp / maxHp;
        if (hpPercent < 0.30) {
            damage = (int)(damage * 1.7);
        } else if (hpPercent <= 0.60) {
            damage = (int)(damage * 1.3);
        }
        return damage;
    }

    private static void printPlayerStatus(String name, int hp, int maxHp, int ammo, int superCharge) {
        int bars = (int)(((double) hp / maxHp) * 10);
        if (bars < 0) bars = 0;
        if (bars > 10) bars = 10;

        System.out.print("[" + name + "]     HP: [");
        printBars(bars);
        System.out.print("] " + hp + "/" + maxHp + " | Набої: " + ammo + "/3 | Супер: [");
        int superBars = (int)(superCharge / 10.0);
        if (superBars > 10) superBars = 10;
        printBars(superBars);
        System.out.println("] " + superCharge + "%" + (superCharge >= 100 ? " (ГОТОВИЙ!)" : ""));
    }

    private static void printBossStatus(int hp, int maxHp) {
        int bars = (int)(((double) hp / maxHp) * 10);
        if (bars < 0) bars = 0;
        if (bars > 10) bars = 10;

        String phase;
        int damage;
        double hpPercent = (double) hp / maxHp;
        if (hpPercent < 0.30) {
            phase = "ENRAGED / GOD MODE (+70%)";
            damage = (int)(700 * 1.7);
        } else if (hpPercent <= 0.60) {
            phase = "ANGRY (+30%)";
            damage = (int)(700 * 1.3);
        } else {
            phase = "СПОКІЙНИЙ";
            damage = 700;
        }

        System.out.print("[Робо-Бос]  HP: [");
        printBars(bars);
        System.out.println("] " + hp + "/" + maxHp + " | Фаза: " + phase + " (Шкода: " + damage + ")");
    }

    private static void printBars(int bars) {
        for (int i = 0; i < bars; i++) {
            System.out.print("█");
        }
        for (int i = bars; i < 10; i++) {
            System.out.print("░");
        }
    }
}
