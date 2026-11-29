public class ExtraCheese extends FoodDecorator {
    public ExtraCheese(Food food) {
        super(food);
    }

    public String getDescription() {
        return food.getDescription() + " | Extra cheese: Tk. 50";
    }

    public double getCost() {
        return food.getCost() + 50;
    }
}
