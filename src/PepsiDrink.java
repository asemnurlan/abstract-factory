public class PepsiDrink implements Drink{
    @Override
    public String name(){
        return "pepsi cola";
    }

    @Override
    public void pour(){
        System.out.println("cool soda drink");
    }
}
