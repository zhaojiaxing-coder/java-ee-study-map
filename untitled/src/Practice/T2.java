package Practice;

public class T2 {
    public static void main(String[] args) {
               /*
// * 题目：一个正整数，它加上100后是一个完全平方数，再
// * 加上168又是一个完全平方数，请问该数是多少？
// */
        for (int i = 0; i < 100000; i++) {
            if (Math.pow((int)Math.sqrt(i + 100), 2) == i + 100) {
                if (Math.pow((int)Math.sqrt(i + 168), 2) == i + 168) {
                    System.out.println(i);
                }
            }
        }
    }

}
