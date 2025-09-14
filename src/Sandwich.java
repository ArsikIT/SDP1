import java.util.EnumSet;
import java.util.List;

public class Sandwich {
    private Size size;
    private List<Ingredient> ingredients;

    public Sandwich(SandwichBuilder builder) {  //constructor taking the builder
        this.size = builder.getSize();
        this.ingredients = builder.getIngredients();
    }

    public String getDescription() {  // returning the text of the sandwich
        return "Sandwich size: " + size + " " + "ingredients: " + ingredients;
    }
    @Override
    public String toString() {
        return "Sandwich{" + "size=" + size + ", ingredients=" + ingredients + '}';
    }
}
