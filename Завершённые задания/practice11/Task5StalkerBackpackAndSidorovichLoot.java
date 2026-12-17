import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class Task5StalkerBackpackAndSidorovichLoot {
    public static final double MAX_SAFE_RADIATION = 50.0;

    public static void demonstrateFailFastOnBackpack(List<Artifact> backpack) {
        List<Artifact> original = new ArrayList<Artifact>(backpack);
        try {
            for (Artifact artifact : backpack) {
                if (artifact.isRadioactiveDud(MAX_SAFE_RADIATION)) backpack.remove(artifact);
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("  ⚡ [Перевірка КПК]: Спроба прямого backpack.remove() у циклі for-each перехоплена -> ConcurrentModificationException!");
            backpack.clear();
            backpack.addAll(original);
        }
    }

    public static int purgeRadioactiveDudsWithIterator(List<Artifact> backpack, double maxRadiation) {
        int removedDuds = 0;
        Iterator<Artifact> iterator = backpack.iterator();
        while (iterator.hasNext()) {
            Artifact current = iterator.next();
            if (current.isRadioactiveDud(maxRadiation)) {
                System.out.println("  ☢️ [Iterator.remove] Викинуто небезпечну пустушку: '" + current.getName() + "' (Радіація: " + current.getRadiationLevel() + " мкЗв/год)");
                iterator.remove();
                removedDuds++;
            }
        }
        return removedDuds;
    }

    public static void distributeAndRankForSidorovich(List<Artifact> cleanLoot,
                                                        List<Artifact> leadContainer,
                                                        List<Artifact> standardPouch) {
        List<Artifact> ranked = new ArrayList<Artifact>(cleanLoot);
        for (int i = 0; i < ranked.size(); i++) {
            int best = i;
            for (int j = i + 1; j < ranked.size(); j++) {
                if (ranked.get(j).getCostKarbovanets() > ranked.get(best).getCostKarbovanets()) best = j;
            }
            Artifact temp = ranked.get(i);
            ranked.set(i, ranked.get(best));
            ranked.set(best, temp);
        }
        cleanLoot.clear();
        cleanLoot.addAll(ranked);

        leadContainer.clear();
        standardPouch.clear();
        for (int i = 0; i < ranked.size(); i++) {
            Artifact artifact = ranked.get(i);
            if (artifact.getCostKarbovanets() >= 15000) leadContainer.add(artifact);
            else standardPouch.add(artifact);
        }
    }

    public static void findTopArtifactAndPrintReceipt(List<Artifact> cleanLoot) {
        int maxCost = Integer.MIN_VALUE;
        Artifact top = null;
        int total = 0;
        for (int i = 0; i < cleanLoot.size(); i++) {
            Artifact artifact = cleanLoot.get(i);
            total += artifact.getCostKarbovanets();
            if (artifact.getCostKarbovanets() > maxCost) {
                maxCost = artifact.getCostKarbovanets();
                top = artifact;
            }
        }

        System.out.println("  📋 Фінальний чек та ранжований список хабару у Сидоровича:");
        for (int i = 0; i < cleanLoot.size(); i++) {
            Artifact artifact = cleanLoot.get(i);
            String medal = i == 0 ? "🥇 #1" : i == 1 ? "🥈 #2" : i == 2 ? "🥉 #3" : "   #" + (i + 1);
            System.out.println("    " + medal + ". '" + artifact.getName() + "' — " + artifact.getCostKarbovanets() + " крб (Фон: " + artifact.getRadiationLevel() + " мкЗв/год)");
        }
        System.out.println("---------------------------------------------------------------------------------------------------");
        if (top != null) System.out.println("  👑 Найдорожчий артефакт рейду: '" + top.getName() + "' (" + maxCost + " крб)");
        System.out.println("  💰 ПІДСУМКОВА ВАРТІСТЬ ЧИСТОГО ХАБАРУ: " + total + " крб");
        System.out.println("  💬 Сидорович: «Непоганий улов із Дикого Сходу Зони. Підійде». ");
    }

    public static void main(String[] args) {
        System.out.println("================ ☢️ S.T.A.L.K.E.R. 2: РЕЙД ДИКИМ СХОДОМ ЗОНИ ТА ЛАВКА СИДОРОВИЧА ☢️ ================");
        System.out.println("Сталкер: Скіф | Маршрут: Дикий Схід Зони -> Бункер Сидоровича | Допустима норма радіації: " + MAX_SAFE_RADIATION + " мкЗв/год");

        List<Artifact> backpack = new ArrayList<Artifact>();
        backpack.add(new Artifact("Бенгальський вогонь", 9500, 14.5));
        backpack.add(new Artifact("Фоняча Пустушка", 0, 92.0));
        backpack.add(new Artifact("Крівник", 18500, 26.0));
        backpack.add(new Artifact("Аномальний Шлак", 1200, 135.4));
        backpack.add(new Artifact("Виверт", 11000, 18.0));
        backpack.add(new Artifact("Іржава Пустушка", 500, 78.5));
        backpack.add(new Artifact("Компас", 45000, 32.0));

        System.out.println("\n[1. ВМІСТ РЮКЗАКА ПІСЛЯ ВИЛАЗКИ (ДО ЧИСТКИ — " + backpack.size() + " об'єктів у ArrayList)]:");
        double radiation = 0.0;
        for (int i = 0; i < backpack.size(); i++) {
            Artifact artifact = backpack.get(i);
            radiation += artifact.getRadiationLevel();
            System.out.println("  " + (i + 1) + ". [" + artifact.toString() + "]");
        }
        System.out.println("Всього знахідок у рюкзаку: " + backpack.size() + " шт. | Сумарний фон рюкзака: " + radiation + " мкЗв/год (⚠️ НЕБЕЗПЕЧНИЙ РІВЕНЬ!)");

        System.out.println("\n[2. ДЕЗАКТИВАЦІЯ ТА ВІДСІЮВАННЯ ПУСТУШОК ЧЕРЕЗ ITERATOR]:");
        demonstrateFailFastOnBackpack(backpack);
        System.out.println("  -> Запускаємо безпечне очищення рюкзака через Iterator<Artifact> та iterator.remove()...");
        int removed = purgeRadioactiveDudsWithIterator(backpack, MAX_SAFE_RADIATION);
        double safeRadiation = 0.0;
        for (Artifact artifact : backpack) safeRadiation += artifact.getRadiationLevel();
        System.out.println("  ✅ Очищення завершено! Вилучено радіоактивних пустушок: " + removed + " шт.");
        System.out.println("  Залишилося чистих артефактів у рюкзаку: " + backpack.size() + " шт. | Безпечний фон: " + safeRadiation + " мкЗв/год");

        List<Artifact> lead = new ArrayList<Artifact>();
        List<Artifact> standard = new ArrayList<Artifact>();
        distributeAndRankForSidorovich(backpack, lead, standard);
        System.out.println("\n[3. КОНТЕЙНЕРИ АРТЕФАКТІВ ТА РАНЖУВАННЯ ЗНАХІДОК ДЛЯ СИДОРОВИЧА]:");
        System.out.println("  🛡️ Свинцевий спецконтейнер (>= 15 000 крб, " + lead.size() + " шт.): " + lead);
        System.out.println("  🎒 Стандартний контейнер   (<  15 000 крб, " + standard.size() + " шт.): " + standard);
        findTopArtifactAndPrintReceipt(backpack);
        System.out.println("===================================================================================");
    }
}
