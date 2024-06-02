package Demo1;

public class T2 {
    /*
    * 实现 Runnable 接口
    * 1. 编写一个类 实现 Runanble接口
    * 2. 重写 run 方法
    * 3.将线程任务代码写进 run 方法里面
    * 4. 创建线程任务资源
    * 5. 创建线程对象 将资源传入
    * 6. 使用线程对象调用 start 方法 开启线程
    */
    public static void main(String[] args) {
//        创建线程任务资源
        MyRunnable myRunnable = new MyRunnable();
//        创建线程对象 将资源传入
        Thread thread = new Thread(myRunnable);
        thread.start();
        for (int i = 0; i < 500; i++) {
            System.out.println("主线程");
        }
    }
}
class MyRunnable implements Runnable{

    @Override
    public void run() {
        for (int i = 0; i < 500; i++) {
            System.out.println("线程");
        }
    }
}
