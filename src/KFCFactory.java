public class KFCFactory implements FastFoodFactory{
    @Override
    public Burger createBurger() {
        return new ChickenBurger();
    }

    @Override
    public Drink createDrink(){
        return new Sprite();
    }
}
