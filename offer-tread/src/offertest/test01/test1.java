package offertest.test01;

/**
 * @ClassName test1
 * @Description
 * @Author ZJX
 * @Date 2025/4/7 19:18
 * @Version 1.0
 **/
public class test1 {
//    三个线程打印
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new MyThread01();
        Thread t2 = new MyThread01();
        Thread t3 = new MyThread01();

        t1.setName("第1个人");
        t2.setName("第2个人");
        t3.setName("第3个人");

        t1.start();
        t2.start();
        t3.start();


    }
}
