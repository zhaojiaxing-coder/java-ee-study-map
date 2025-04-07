package offertest.test03;

/**
 * @ClassName MyThread03
 * @Description
 * @Author ZJX
 * @Date 2025/4/7 21:29
 * @Version 1.0
 **/
public class MyThread03 extends Thread{

    static int count = 1;

    @Override
    public void run() {
        while (count <= 100){
            synchronized (MyThread03.class){

            }
            count++;
        }
    }
}
