package Demo;

import Demo.Animal;

public class cat extends Animal {
    public cat(String name) {
        super(name);
    }

    @Override
    public void cry() {
        System.out.println("小猫喵喵叫");
    }
}
