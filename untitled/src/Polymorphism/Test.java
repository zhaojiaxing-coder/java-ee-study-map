package Polymorphism;

public class Test {
    public static void main(String[] args) {
        Laptop laptop = new Laptop();
        laptop.start();
        Mouse mouse = new Mouse();
        Keyboard keyboard = new Keyboard();
        laptop.useUSB(mouse);
        laptop.useUSB(keyboard);
        laptop.close();
    }
}
