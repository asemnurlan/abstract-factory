//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FastFoodFactory kfcFactory = new KFCFactory();
        Burger kfcBurger = kfcFactory.createBurger();
        kfcBurger.prepare();
        System.out.println("Order - " + kfcBurger.name());

        FastFoodFactory makFactory = new MakFactory();
        Burger makBurger = makFactory.createBurger();
        makBurger.prepare();
        System.out.println("Order - " + makBurger.name());

        FastFoodFactory makFactory1 = new MakFactory();
        Drink pepsi=makFactory1.createDrink();
        pepsi.pour();
        System.out.println("Order - " + pepsi.name());
    }
}