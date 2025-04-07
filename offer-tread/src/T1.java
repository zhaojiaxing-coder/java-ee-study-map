/**
 * @ClassName T1
 * @Description
 * @Author ZJX
 * @Date 2025/4/6 21:38
 * @Version 1.0
 **/
public class T1 extends Thread{

//  继承Thread 重写run方法

    @Override
    public void run() {
        System.out.println(1);
    }

    public static void main(String[] args) {
        Thread thread = new T1();
        thread.start();
    }
}
