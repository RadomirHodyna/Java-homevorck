import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class PlayerInventory {
    private final HashMap<String, GameItem> catalog = new HashMap<String, GameItem>();
    private final HashMap<String, Integer> quantities = new HashMap<String, Integer>();
    private final HashMap<String, Recipe> recipes = new HashMap<String, Recipe>();

    public void addItem(GameItem item, int count) {
        if (item == null) return;
        catalog.put(item.getId(), item);
        if (count > 0) quantities.put(item.getId(), quantities.getOrDefault(item.getId(), 0) + count);
    }

    public void registerRecipe(Recipe recipe) {
        if (recipe != null) recipes.put(recipe.getRecipeId(), recipe);
    }

    public boolean canCraft(String recipeId) {
        Recipe recipe = recipes.get(recipeId);
        if (recipe == null) return false;
        for (Map.Entry<String, Integer> entry : recipe.getIngredientsCopy().entrySet()) {
            if (quantities.getOrDefault(entry.getKey(), 0) < entry.getValue()) return false;
        }
        return true;
    }

    public boolean craft(String recipeId) {
        Recipe recipe = recipes.get(recipeId);
        if (recipe == null) return false;
        if (!canCraft(recipeId)) {
            for (Map.Entry<String, Integer> entry : recipe.getIngredientsCopy().entrySet()) {
                int needed = entry.getValue();
                int available = quantities.getOrDefault(entry.getKey(), 0);
                if (available < needed) {
                    System.out.println("  ❌ Неможливо скрафтити " + recipeId + ": не вистачає ресурсів (" + entry.getKey() + " залишилось " + available + ", потрібно " + needed + ")");
                    return false;
                }
            }
            return false;
        }

        for (Map.Entry<String, Integer> entry : recipe.getIngredientsCopy().entrySet()) {
            String id = entry.getKey();
            quantities.put(id, quantities.get(id) - entry.getValue());
        }
        CraftedItem result = recipe.getResult();
        addItem(result, 1);
        System.out.println("  ✅ Скрафчено: " + result.getName() + " [Сила: " + result.getPower() + "]");
        return true;
    }

    public int cleanEmptySlots() {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> iterator = quantities.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            if (entry.getValue() <= 0) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    public HashMap<String, Double> getWeightByCategory() {
        HashMap<String, Double> weight = new HashMap<String, Double>();
        for (Map.Entry<String, Integer> entry : quantities.entrySet()) {
            GameItem item = catalog.get(entry.getKey());
            if (item != null) {
                double value = item.getUnitWeight() * entry.getValue();
                weight.put(item.getCategory(), weight.getOrDefault(item.getCategory(), 0.0) + value);
            }
        }
        return weight;
    }

    public int getQuantity(String itemId) { return quantities.getOrDefault(itemId, 0); }
    public GameItem getCatalogItem(String itemId) { return catalog.get(itemId); }
}
