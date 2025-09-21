public class MakFactory implements FastFoodFactory{
    @Override
    public Burger createBurger(){
        return new BeefBurger();
    }

    @Override
    public Drink createDrink(){
        return new PepsiDrink();
    }
}
