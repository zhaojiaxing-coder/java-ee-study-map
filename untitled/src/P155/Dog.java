package P155;

public class Dog extends Animal{
    @Override
    public void cry() {
        System.out.println("汪汪汪");
    }

    @Override
    public String getAnimalName() {
        return "小狗狗";
    }
}
