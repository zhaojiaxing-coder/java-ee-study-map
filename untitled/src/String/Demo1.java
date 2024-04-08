package String;

public class Demo1 {
    public static void main(String[] args) {
//        字符串常量池
        String s1 = ("111");
        String s2 = "111";
        System.out.println(s1 == s2);
    }
}
