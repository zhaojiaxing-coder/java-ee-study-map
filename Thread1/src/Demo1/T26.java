package Demo1;


import java.util.Timer;
import java.util.TimerTask;

public class T26 {
//    定时器
    public static void main(String[] args) {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("timer 1000");
            }
        },1000);
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("timer 2000");
            }
        },2000);
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("timer 3000");
            }
        },3000);
        System.out.println("hello main");
    }
}
