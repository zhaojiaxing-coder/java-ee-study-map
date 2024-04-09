package String;

import java.util.Scanner;

public class D3 {
    public static void main(String[] args) {
//        字符串替换   replace
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入: ");
        String s = scanner.next();
        String replace = s.replace("tmd", "***");
        System.out.println(replace);
//        我好想逃 却逃不掉

    }
}
