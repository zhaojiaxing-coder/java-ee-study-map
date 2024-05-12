package T6_2;

import java.util.Objects;

public class Cat extends PetImp {


    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Cat){
            Cat cat = (Cat) obj;
            boolean equals = name.equals(cat.getName()) && age == cat.getAge();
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
