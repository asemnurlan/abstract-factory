public class ChickenBurger implements Burger{
    @Override
    public String name(){
        return "Chicken Burger";
    }

    @Override
    public void prepare(){
        System.out.println("Very tasty , delicious burger");
    }
}
