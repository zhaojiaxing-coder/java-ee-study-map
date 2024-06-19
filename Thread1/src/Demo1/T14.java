package Demo1;

class Test{
    private int count = 0;
    public void add(){
        synchronized (Test.class){
            count++;
        }
    }

    public int getCount() {
        return count;
    }
}
public class T14 {
    public static void main(String[] args) throws InterruptedException {
        Test test = new Test();
        Thread t1 = new Thread(()->{
            for (int i = 0; i < 100000; i++) {
                test.add();
            }
        });
        Thread t2 = new Thread(()->{
            for (int i = 0; i < 100000; i++) {
                test.add();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(test.getCount());
    }
}
