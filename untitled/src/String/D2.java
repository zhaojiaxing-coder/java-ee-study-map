package String;

import java.util.Scanner;

public class D2 {
    public static void main(String[] args) {
        /*
        * 需求: 以字符串的形式从键盘接收一个手机号, 将中间四位号码屏蔽
        *  最终效果为: 156****1234
        */
//        使用字符串截取来实现
//        1.键盘输入字符串
//        2.截取前三位  截取后四位  最后拼接

        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入您的手机号");
        String s = scanner.next();
        String s1 = s.substring(0, 3);//截取前三位
        String s2 = s.substring(7);//截取后四位
        System.out.println(s1+"****"+s2);
    }
}
