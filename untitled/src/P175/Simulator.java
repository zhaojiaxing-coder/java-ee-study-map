package P175;

public class Simulator {
    public void playSound(Animal animal){
        System.out.println(animal.getAnimalName()+"类的叫声");
        animal.cry();
    }
}
