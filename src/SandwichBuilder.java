import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
public class SandwichBuilder {
    private Size size;
    private List<Ingredient> ingredients = new ArrayList<>();

    public SandwichBuilder setSize(Size size) {   // setting the size
        this.size = size;
        return this;
    }

    public SandwichBuilder addIngredient(Ingredient ingredient) {  // adding ingredients
        ingredients.add(ingredient);
        return this;
    }

    public Sandwich build() {  // creating a new sandwich
        return new Sandwich(this);
    }

    public Size getSize() {  // getters for throwing info to Sandwich
        return size;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }


}
