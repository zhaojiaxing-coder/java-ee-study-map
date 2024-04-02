package P175;

public class Dog implements Animal{
    @Override
    public void cry() {
        System.out.println("汪汪汪");
    }

    @Override
    public String getAnimalName() {
        return "小狗狗";
    }
}
