public class ExtraSauce extends FoodDecorator {
    public ExtraSauce(Food food) {
        super(food);
    }

    public String getDescription() {
        return food.getDescription() + " | Extra sauce: Tk. 30";
    }

    public double getCost() {
        return food.getCost() + 30;
    }
}
