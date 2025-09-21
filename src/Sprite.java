public class Sprite implements Drink{
    @Override
    public String name(){
        return "sprite soda";
    }

    @Override
    public void pour(){
        System.out.println("cool soda");
    }
}
