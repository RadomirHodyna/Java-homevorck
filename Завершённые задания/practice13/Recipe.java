import java.util.HashMap;

public class Recipe {
    private final String recipeId;
    private final CraftedItem result;
    private final HashMap<String, Integer> ingredients = new HashMap<String, Integer>();

    public Recipe(String recipeId, CraftedItem result) {
        this.recipeId = recipeId;
        this.result = result;
    }

    public void addIngredient(String itemId, int qty) {
        if (qty > 0) ingredients.put(itemId, qty);
    }
    public String getRecipeId() { return recipeId; }
    public CraftedItem getResult() { return result; }
    public HashMap<String, Integer> getIngredientsCopy() { return new HashMap<String, Integer>(ingredients); }
}
