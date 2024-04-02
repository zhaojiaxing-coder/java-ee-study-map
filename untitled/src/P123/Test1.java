package P123;

public class Test1 {
    public static void main(String[] args) {
        CPU cpu= new CPU(2020);
        HardDisk hardDisk = new HardDisk(200);
        PC pc = new PC();
        pc.setCpu(cpu);
        pc.setHardDisk(hardDisk);
        pc.show();
    }
}
