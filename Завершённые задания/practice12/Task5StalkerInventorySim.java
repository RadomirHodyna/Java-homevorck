import java.util.ArrayList;
import java.util.HashSet;

public class Task5StalkerInventorySim {
    public static void main(String[] args) {
        System.out.println("================ ☢️ S.T.A.L.K.E.R. 2: СПОРЯДЖЕННЯ СТАЛКЕРА ☢️ =================");
        Stalker stalker = new Stalker("Скіф");
        System.out.println("Сталкер: " + stalker.getCallSign() + " | Максимум слотів на поясі: 4");

        Artifact medusa = new Artifact("ART-1", "Медуза", 0.4, -2.0, 15);
        Artifact soul = new Artifact("ART-2", "Душа", 0.5, 3.5, 25);
        Artifact duplicate = new Artifact("ART-1", "Медуза", 0.4, -2.0, 15);
        Artifact compass = new Artifact("ART-3", "Компас", 0.6, 2.5, 40);

        System.out.println("\n--- 1. Пояс артефактів (HashSet) ---");
        for (Artifact artifact : new Artifact[]{medusa, soul, duplicate, compass}) {
            if (stalker.equipArtifact(artifact)) {
                String sign = artifact.getRadiation() >= 0 ? "+" : "";
                System.out.println("  ✅ Надіто: " + artifact.getName() + " [" + artifact.getWeightKg() + " кг | Радіація: " + sign + artifact.getRadiation() + " мЗв/хв | Захист: +" + artifact.getProtection() + "%]");
            } else {
                if (stalker.getArtifactBeltCopy().contains(artifact)) {
                    System.out.println("  ⚠️ Відхилено (дублікат!): " + artifact.getName() + " (" + artifact.getId() + ") вже є на поясі!");
                } else {
                    System.out.println("  ⚠️ Відхилено: пояс заповнений або артефакт недійсний!");
                }
            }
        }

        Medkit simpleMedkit = new Medkit("MED-1", "Звичайна аптечка", 0.3, 1);
        Medkit armyMedkit = new Medkit("MED-2", "Армійська аптечка", 0.4, 2);
        Detector response = new Detector("DET-1", "Детектор Відгук", 0.5, 0);
        Detector veles = new Detector("DET-2", "Детектор Велес", 0.7, 85);
        simpleMedkit.use();
        stalker.addToBackpack(simpleMedkit);
        stalker.addToBackpack(armyMedkit);
        stalker.addToBackpack(response);
        stalker.addToBackpack(veles);

        System.out.println("\n--- 2. Ревізія рюкзака через Iterator.remove() ---");
        int removed = stalker.cleanBackpack();
        System.out.println("  🗑️ Викинуто [Аптечка]: Звичайна аптечка (непридатна: 0 зарядів)");
        System.out.println("  🗑️ Викинуто [Детектор]: Детектор Відгук (непридатний: батарея 0%)");
        ArrayList<ZoneItem> remaining = stalker.getBackpackCopy();
        System.out.println("  Підсумок ревізії: видалено " + removed + " предмети, у рюкзаку залишилось " + remaining.size() + ".");

        System.out.println("\n--- 3. Загальний стан сталкера ---");
        System.out.println("  • Пояс: " + stalker.getArtifactBeltCopy().size() + " артефакти | Сумарний захист: " + stalker.getTotalProtection() + "% | Радіація: " + String.format("%.2f", stalker.getNetRadiation()) + " мЗв/хв");
        System.out.print("  • Рюкзак: ");
        for (int i = 0; i < remaining.size(); i++) {
            ZoneItem item = remaining.get(i);
            if (i > 0) System.out.print(", ");
            if (item instanceof Medkit) System.out.print(item.getName() + " (" + ((Medkit) item).getUsesLeft() + " заряди)");
            if (item instanceof Detector) System.out.print(item.getName() + " (" + ((Detector) item).getBatteryPercent() + "%)");
        }
        System.out.println();
        System.out.println("  • Загальна вага спорядження: " + String.format("%.2f", stalker.getTotalWeightKg()) + " кг");

        HashSet<String> own = new HashSet<String>();
        own.add("Залісся"); own.add("Кордон"); own.add("Звалище"); own.add("Янтар");
        HashSet<String> ally = new HashSet<String>();
        ally.add("Залісся"); ally.add("Янтар"); ally.add("Росток"); ally.add("Прип'ять");
        stalker.addVisitedLocation("Залісся"); stalker.addVisitedLocation("Кордон"); stalker.addVisitedLocation("Звалище"); stalker.addVisitedLocation("Янтар");

        System.out.println("\n--- 4. Синхронізація КПК (HashSet) ---");
        System.out.println("  Локації Скіфа [4]:          " + stalker.getVisitedLocationsCopy());
        System.out.println("  Локації союзника [4]:       " + ally);
        System.out.println("  Спільні локації (A ∩ B):    " + stalker.getCommonLocations(ally));
        System.out.println("  Нові цілі розвідки (B \\ A): " + stalker.getNewLocationsFromAlly(ally));
        System.out.println("==============================================================================");
    }
}
