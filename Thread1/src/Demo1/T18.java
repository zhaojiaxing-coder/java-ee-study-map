package Demo1;

public class T18 {
    public static void main(String[] args) {
//        手写一个死锁代码

        Object a = new Object();
        Object b = new Object();
        Thread thread = new Thread(()->{
            synchronized (a){
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (b){
                    System.out.println("hello");
                }
            }
        });
        Thread thread1 = new Thread(()->{
            synchronized (b){
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (a){
                    System.out.println("1111");
                }
            }
        });
        thread1.start();thread.start();
    }
}
