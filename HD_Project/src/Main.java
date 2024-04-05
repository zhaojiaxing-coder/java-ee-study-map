public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        System.out.println(optimizedFibonacciSum(5));
    }
    public static int optimizedFibonacciSum(int N) {
        if (N <= 0) return 0;
        if (N == 1) return 1;

        int a = 1, b = 1;
        for (int i = 2; i <= N + 1; i++) {
            int next = a + b;
            a = b;
            b = next;
        }
        return b - 1;
    }



}