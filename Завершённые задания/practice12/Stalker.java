import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class Stalker {
    private final String callSign;
    private final HashSet<Artifact> artifactBelt;
    private final ArrayList<ZoneItem> backpack;
    private final HashSet<String> visitedLocations;

    public Stalker(String callSign) {
        this.callSign = callSign;
        artifactBelt = new HashSet<Artifact>();
        backpack = new ArrayList<ZoneItem>();
        visitedLocations = new HashSet<String>();
    }

    public boolean equipArtifact(Artifact art) {
        if (art == null || artifactBelt.size() >= 4) return false;
        return artifactBelt.add(art);
    }
    public void addToBackpack(ZoneItem item) { if (item != null) backpack.add(item); }
    public int cleanBackpack() {
        int removed = 0;
        Iterator<ZoneItem> iterator = backpack.iterator();
        while (iterator.hasNext()) {
            ZoneItem item = iterator.next();
            if (!item.isUsable()) { iterator.remove(); removed++; }
        }
        return removed;
    }
    public double getTotalWeightKg() {
        double total = 0.0;
        for (Artifact artifact : artifactBelt) total += artifact.getWeightKg();
        for (ZoneItem item : backpack) total += item.getWeightKg();
        return total;
    }
    public double getNetRadiation() { double total = 0.0; for (Artifact artifact : artifactBelt) total += artifact.getRadiation(); return total; }
    public int getTotalProtection() { int total = 0; for (Artifact artifact : artifactBelt) total += artifact.getProtection(); return total; }

    public void addVisitedLocation(String location) { visitedLocations.add(location); }
    public HashSet<String> getVisitedLocationsCopy() { return new HashSet<String>(visitedLocations); }
    public HashSet<String> getCommonLocations(HashSet<String> ally) {
        HashSet<String> common = new HashSet<String>(visitedLocations);
        common.retainAll(ally);
        return common;
    }
    public HashSet<String> getNewLocationsFromAlly(HashSet<String> ally) {
        HashSet<String> newLocations = new HashSet<String>(ally);
        newLocations.removeAll(visitedLocations);
        return newLocations;
    }
    public String getCallSign() { return callSign; }
    public HashSet<Artifact> getArtifactBeltCopy() { return new HashSet<Artifact>(artifactBelt); }
    public ArrayList<ZoneItem> getBackpackCopy() { return new ArrayList<ZoneItem>(backpack); }
}
