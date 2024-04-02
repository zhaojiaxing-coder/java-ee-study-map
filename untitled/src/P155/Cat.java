package P155;


public class Cat extends Animal{
    @Override
    public void cry() {
        System.out.println("喵喵喵");
    }

    @Override
    public String getAnimalName() {
        return "小喵咪";
    }
}
