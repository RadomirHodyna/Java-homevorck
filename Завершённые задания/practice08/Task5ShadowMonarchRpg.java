public class Task5ShadowMonarchRpg {
    public static void main(String[] args) {
        System.out.println("================ ⚔️ SOLO LEVELING: ПІДЗЕМЕЛЛЯ S-РАНГУ ⚔️ =================");
        ShadowMonarch jinwoo = new ShadowMonarch("Сон Джін-Ву", 45, 1200, 300, 180, 45);
        System.out.println("[ДОСЬЄ МИСЛИВЦЯ]:\n" + jinwoo);

        DungeonBoss igris = new DungeonBoss("Лицар Ігріс", "Елітний лицар підземелля", 50, 800, 150, 35);
        System.out.println("\n[БОЙОВИЙ ВОРОГ]: " + igris);
        for (int round = 1; round <= 4 && igris.isAlive(); round++) {
            int damage = jinwoo.performAttack();
            int actual = igris.takeDamage(damage);
            System.out.println("Раунд " + round + ": атака «Повстання Тіней» завдає " + actual + " чистої шкоди. Ігріс HP=" + igris.getHp() + "/" + igris.getMaxHp());
        }
        if (!igris.isAlive()) {
            jinwoo.arise("Лицар Ігріс (+90 ATK)", 90);
        }

        DungeonBoss beru = new DungeonBoss("Король Мурах Беру", "Кошмар Острова Чеджу", 80, 2500, 260, 60);
        System.out.println("\n[БОС КАМЕРИ]: " + beru);
        jinwoo.arise("Залізний Танк (+70 ATK)", 70);
        for (int round = 1; round <= 8 && beru.isAlive() && jinwoo.isAlive(); round++) {
            int damage = jinwoo.performAttack();
            int skillDamage = jinwoo.useManaSkill("Вибух Тіней", 20, 1.25);
            int actual = beru.takeDamage(round % 2 == 0 ? damage : skillDamage);
            System.out.println("Раунд " + round + ": атака Монарха завдала " + actual + " шкоди. HP боса=" + beru.getHp() + "/" + beru.getMaxHp());
            if (beru.isAlive()) jinwoo.takeDamage(beru.performAttack());
        }

        if (!beru.isAlive()) {
            System.out.println("🏆 ПЕРЕМОГА! Боса Король Мурах Беру подолано!");
            jinwoo.levelUp();
            jinwoo.arise("Генерал Беру (+180 ATK)", 180);
        }
        System.out.println("\n[ФІНАЛЬНЕ ДОСЬЄ]:\n" + jinwoo);
    }
}
