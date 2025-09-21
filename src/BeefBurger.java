public class BeefBurger implements Burger{
    @Override
    public String name(){
        return "beef burger";
    }

    @Override
    public void prepare(){
        System.out.println("Very tasty , delicious burger");
    }
}
