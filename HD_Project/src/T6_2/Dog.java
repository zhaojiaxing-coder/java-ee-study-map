package T6_2;

public class Dog implements Pet{
    private String name;
    private int age;

    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Dog){
            Dog dog = (Dog) obj;
            boolean equals = name.equals(dog.getName()) && age == dog.getAge();
            return equals;
        }
        return false;
    }

    @Override
    public String toString() {
        return getName()+"  "+getAge();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }
}
