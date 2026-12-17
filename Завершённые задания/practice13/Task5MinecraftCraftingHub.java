import java.util.HashMap;
import java.util.Map;

public class Task5MinecraftCraftingHub {
    public static void main(String[] args) {
        System.out.println("================ ⛏️ MINECRAFT: ІНВЕНТАР ТА КРАФТ-СТІЛ ⛏️ ================");
        PlayerInventory inventory = new PlayerInventory();

        ResourceItem wood = new ResourceItem("WOOD", "Деревина", 0.5);
        ResourceItem iron = new ResourceItem("IRON", "Залізний злиток", 1.2);
        ResourceItem coal = new ResourceItem("COAL", "Вугілля", 0.3);
        inventory.addItem(wood, 4);
        inventory.addItem(iron, 3);
        inventory.addItem(coal, 2);

        Recipe swordRecipe = new Recipe("R-SWORD", new CraftedItem("SWORD", "Залізний меч", 2.0, 45));
        swordRecipe.addIngredient("IRON", 2);
        swordRecipe.addIngredient("WOOD", 1);
        inventory.registerRecipe(swordRecipe);

        Recipe torchRecipe = new Recipe("R-TORCH", new CraftedItem("TORCH", "Смолоскип", 0.4, 10));
        torchRecipe.addIngredient("COAL", 2);
        torchRecipe.addIngredient("WOOD", 1);
        inventory.registerRecipe(torchRecipe);

        System.out.println("\n--- 1. Крафт предметів ---");
        inventory.craft("R-SWORD");
        inventory.craft("R-SWORD");
        inventory.craft("R-TORCH");

        System.out.println("\n--- 2. Очищення порожніх слотів через Iterator ---");
        int cleaned = inventory.cleanEmptySlots();
        System.out.println("  🗑️ Очищено порожніх слотів: " + cleaned + " (COAL -> 0)");

        System.out.println("\n--- 3. Стан інвентаря ---");
        String[] ids = {"WOOD", "IRON", "SWORD", "TORCH"};
        for (String id : ids) {
            int qty = inventory.getQuantity(id);
            if (qty > 0) {
                GameItem item = inventory.getCatalogItem(id);
                double weight = item.getUnitWeight() * qty;
                System.out.println("  • [" + item.getCategory() + "] " + item.getName() + ": " + qty + " шт. (" + String.format("%.2f", weight) + " кг)");
            }
        }

        System.out.println("\n--- 4. Вага за категоріями (HashMap) ---");
        HashMap<String, Double> weights = inventory.getWeightByCategory();
        double resources = weights.getOrDefault("Ресурс", 0.0);
        double equipment = weights.getOrDefault("Спорядження", 0.0);
        System.out.println("  • Ресурс:      " + String.format("%.2f", resources) + " кг");
        System.out.println("  • Спорядження: " + String.format("%.2f", equipment) + " кг");
        System.out.println("  🎒 Загальна вага рюкзака: " + String.format("%.2f", resources + equipment) + " кг");
        System.out.println("========================================================================");
    }
}
