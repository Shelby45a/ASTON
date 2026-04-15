class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    public String getDescription() {
        return coffee.getDescription() + ", молоко";
    }

    public int cost() {
        return coffee.cost() + 20;
    }
}