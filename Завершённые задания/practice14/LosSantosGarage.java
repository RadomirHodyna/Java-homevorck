import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class LosSantosGarage<K, T extends Vehicle> {
    private final LinkedHashMap<K, T> vehiclesByPlate = new LinkedHashMap<K, T>();
    private final EnumMap<District, ArrayList<K>> districtSafehouses =
            new EnumMap<District, ArrayList<K>>(District.class);

    public LosSantosGarage() {
        for (District district : District.values()) districtSafehouses.put(district, new ArrayList<K>());
    }

    public void parkVehicle(K plateKey, T vehicle, District district) {
        if (plateKey == null || vehicle == null || district == null) return;
        vehiclesByPlate.put(plateKey, vehicle);
        ArrayList<K> keys = districtSafehouses.get(district);
        if (!keys.contains(plateKey)) keys.add(plateKey);
    }

    public T findByPlate(K plateKey) { return vehiclesByPlate.get(plateKey); }

    public boolean upgradeSportsCarTurbo(K plateKey, int extraSpeed) {
        T vehicle = findByPlate(plateKey);
        if (vehicle instanceof SportsCar) {
            SportsCar sportsCar = (SportsCar) vehicle;
            sportsCar.installTurboUpgrade(extraSpeed);
            return true;
        }
        return false;
    }

    public TreeMap<Integer, String> getTopSpeedRanking() {
        TreeMap<Integer, String> ranking = new TreeMap<Integer, String>(Collections.reverseOrder());
        for (T vehicle : vehiclesByPlate.values()) {
            ranking.put(vehicle.getEffectiveTopSpeed(), vehicle.getLicensePlate() + " (" + vehicle.getModel() + ")");
        }
        return ranking;
    }

    public int confiscateDestroyedOrWanted() {
        int removedCount = 0;
        Iterator<Map.Entry<K, T>> iterator = vehiclesByPlate.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<K, T> entry = iterator.next();
            T vehicle = entry.getValue();
            if (vehicle.getDurability() == 0 || vehicle.isWanted()) {
                if (vehicle.getDurability() == 0) {
                    System.out.println("  🚨 [Iterator.remove] Списано розбите авто (міцність 0%): " + vehicle.getLicensePlate() + " (" + vehicle.getModel() + ")");
                } else {
                    System.out.println("  🚔 [Iterator.remove] Конфісковано авто в розшуку LSPD:   " + vehicle.getLicensePlate() + " (" + vehicle.getModel() + ")");
                }
                iterator.remove();
                removedCount++;
                for (ArrayList<K> keys : districtSafehouses.values()) keys.remove(entry.getKey());
            }
        }
        return removedCount;
    }

    public double calculateTotalFleetValue() {
        double total = 0.0;
        for (T vehicle : vehiclesByPlate.values()) total += vehicle.calculateMarketValue();
        return total;
    }

    public Map<K, T> getVehiclesSnapshot() { return new LinkedHashMap<K, T>(vehiclesByPlate); }

    public EnumMap<District, ArrayList<K>> getDistrictSafehousesCopy() {
        EnumMap<District, ArrayList<K>> copy = new EnumMap<District, ArrayList<K>>(District.class);
        for (District district : District.values()) {
            copy.put(district, new ArrayList<K>(districtSafehouses.get(district)));
        }
        return copy;
    }
}
