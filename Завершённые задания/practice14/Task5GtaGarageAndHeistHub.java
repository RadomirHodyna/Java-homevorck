import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;
import java.util.TreeMap;

public class Task5GtaGarageAndHeistHub {
    public static void main(String[] args) {
        System.out.println("================ 🏎️ GTA: ЛОС-САНТОС — ГАРАЖ ТА ХАБ ПОГРАБУВАНЬ 🏎️ =================");
        LosSantosGarage<String, Vehicle> hub = new LosSantosGarage<String, Vehicle>();

        SportsCar comet = new SportsCar("LS-001", "Pfister Comet SR", 1145000.0, 290, 95, false, 15);
        ArmoredVehicle kuruma = new ArmoredVehicle("LS-002", "Karin Kuruma (Armored)", 698000.0, 235, 100, false, 4);
        SportsCar zentorno = new SportsCar("LS-003", "Pegassi Zentorno", 725000.0, 310, 0, false, 20);
        ArmoredVehicle insurgent = new ArmoredVehicle("LS-004", "HVY Insurgent Pick-Up", 1795000.0, 210, 88, true, 5);
        SportsCar itali = new SportsCar("LS-005", "Grotti Itali GTO", 1965000.0, 318, 100, false, 10);

        hub.parkVehicle("LS-001", comet, District.VINEWOOD);
        hub.parkVehicle("LS-002", kuruma, District.DOWNTOWN);
        hub.parkVehicle("LS-003", zentorno, District.DEL_PERRO);
        hub.parkVehicle("LS-004", insurgent, District.GROVE_STREET);
        hub.parkVehicle("LS-005", itali, District.VINEWOOD);

        System.out.println("[1. ПАРКУВАННЯ 5 АВТО У LINKEDHASHMAP ТА ОБЛІК ПО РАЙОНАХ В ENUMMAP]:");
        printInitialVehicle("VINEWOOD", comet);
        printInitialVehicle("DOWNTOWN", kuruma);
        printInitialVehicle("DEL_PERRO", zentorno);
        printInitialVehicle("GROVE_STREET", insurgent);
        printInitialVehicle("VINEWOOD", itali);

        Vehicle found = hub.findByPlate("LS-001");
        System.out.println("\n[2. МИТТЄВИЙ ПОШУК ЗА НОМЕРОМ (O(1)) ТА ТЮНІНГ У LOS SANTOS CUSTOMS]:");
        System.out.println("  🔍 Знайдено за O(1): LS-001 -> " + found.getModel() + " (поточна швидкість: " + found.getEffectiveTopSpeed() + " км/год)");
        hub.upgradeSportsCarTurbo("LS-001", 35);
        System.out.println("  🔧 Встановлено турбо-тюнінг (+35 км/год) на LS-001!");
        System.out.println("     Нова ефективна швидкість: " + comet.getEffectiveTopSpeed() + " км/год | Нова вартість: $" + String.format("%,.2f", comet.calculateMarketValue()));

        System.out.println("\n  🏁 Динамічний рейтинг швидкості ДО зачистки — getTopSpeedRanking() (TreeMap, reverseOrder):");
        printRanking(hub.getTopSpeedRanking());

        System.out.println("\n[3. КОНФІСКАЦІЯ РОЗБИТИХ ТА РОЗШУКУВАНИХ АВТО ЧЕРЕЗ ITERATOR.REMOVE()]:");
        int removed = hub.confiscateDestroyedOrWanted();
        System.out.println("  Всього видалено: " + removed + " авто | Облік районів в EnumMap оновлено!");

        System.out.println("\n[4. ФІНАЛЬНИЙ СТАН АВТОПАРКУ ПІСЛЯ ЗАЧИСТКИ]:");
        System.out.println("  Порядок паркування в гаражі (LinkedHashMap, " + hub.getVehiclesSnapshot().size() + " авто):");
        int index = 1;
        for (Map.Entry<String, Vehicle> entry : hub.getVehiclesSnapshot().entrySet()) {
            Vehicle vehicle = entry.getValue();
            System.out.println("    " + index++ + ". " + vehicle.getLicensePlate() + " | " + vehicle.getVehicleClass() + " | " + vehicle.getModel() + " | " + vehicle.getEffectiveTopSpeed() + " км/год | Вартість: $" + String.format("%,.2f", vehicle.calculateMarketValue()));
        }

        System.out.println("\n  Облік схованок по районах Лос-Сантоса (EnumMap):");
        EnumMap<District, ArrayList<String>> areas = hub.getDistrictSafehousesCopy();
        printDistrict("VINEWOOD", areas.get(District.VINEWOOD));
        printDistrict("DOWNTOWN", areas.get(District.DOWNTOWN));
        printDistrict("DEL_PERRO", areas.get(District.DEL_PERRO));
        printDistrict("GROVE_STREET", areas.get(District.GROVE_STREET));

        System.out.println("\n  Актуальний рейтинг швидкості — getTopSpeedRanking() (TreeMap, O(log n)):");
        printRanking(hub.getTopSpeedRanking());
        System.out.println("\n  💰 Поліморфна загальна вартість готового до пограбування автопарку: $" + String.format("%,.2f", hub.calculateTotalFleetValue()));
        System.out.println("===================================================================================");
    }

    private static void printInitialVehicle(String district, Vehicle vehicle) {
        System.out.println("  + [" + district + "] " + vehicle.getLicensePlate() + " | " + vehicle.getVehicleClass() + " | " + vehicle.getModel() + " | " + vehicle.getEffectiveTopSpeed() + " км/год | Міцність: " + vehicle.getDurability() + "% | $" + String.format("%,.2f", vehicle.calculateMarketValue()) + (vehicle.isWanted() ? " [WANTED!]" : ""));
    }

    private static void printDistrict(String name, ArrayList<String> keys) {
        System.out.println("    " + name + " -> " + keys.size() + " авто " + keys);
    }

    private static void printRanking(TreeMap<Integer, String> ranking) {
        int place = 1;
        for (Map.Entry<Integer, String> entry : ranking.entrySet()) {
            System.out.println("     #" + place++ + " | " + entry.getKey() + " км/год — " + entry.getValue());
        }
    }
}
