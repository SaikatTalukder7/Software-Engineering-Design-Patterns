public class ExtraMeat extends FoodDecorator {
    public ExtraMeat(Food food) {
        super(food);
    }

    public String getDescription() {
        return food.getDescription() + " | Extra meat: Tk. 100";
    }

    public double getCost() {
        return food.getCost() + 100;
    }
}
