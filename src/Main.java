public class Main {
    public static void main(String[] args) {
        Sandwich sandwich = new SandwichBuilder()
                .setSize(Size.Large)
                .addIngredient(Ingredient.Cheese)
                .addIngredient(Ingredient.Cucumber)
                .addIngredient(Ingredient.Tomato)
                .addIngredient(Ingredient.Pepperoni)
                .addIngredient(Ingredient.Chicken)
                .build();

        System.out.println(sandwich);
    }
}
