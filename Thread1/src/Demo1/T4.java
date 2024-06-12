package Demo1;

public class T4 {
    public static void main(String[] args) {
        Thread thread = new Thread(()->{
            System.out.println(11111);
        });
              thread.start();
    }
}


