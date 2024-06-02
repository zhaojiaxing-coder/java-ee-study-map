package Demo1;

public class T1 {
//    第一种多线程方式 继承 Thread类
    /*
    * 1.编写一个类 继承Thread
    * 2. 重写 run 方法
    * 3. 将进程任务写在run方法里面
    * 4. 创建线程对象
    * 5. 调用start方法开启线程
    * 细节: 调用 start方法开启线程 会自动调用 run方法
    */
    public static void main(String[] args) {
        Mythread mythread1 = new Mythread();
        Mythread mythread2 = new Mythread();
        mythread2.start();
        mythread1.start();
    }
}
class Mythread extends Thread{
    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            System.out.println("多线程调用"+i);
        }
    }
}