package Practice;

public class Tets1 {
//有一分数序列：2/1，3/2，5/3，8/5，13/8，21/13...求出这个数列的
// * 前20项之和。
    public static void main(String[] args) {
        int a = 2;
        int b = 1;
        double sum = 0;
        for (int i = 0; i < 20; i++) {
            sum += (double)a / b; // 确保进行的是浮点数除法
            int temp = a;
            a = a + b;
            b = temp;
        }
        System.out.println(sum);
    }

}
