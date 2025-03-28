import java.util.Scanner;

/**
 * @ClassName LanQiao
 * @Description
 * @Author ZJX
 * @Date 2025/3/27 18:56
 * @Version 1.0
 **/
public class LanQiao {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int q = scan.nextInt();
        for (int i = 0; i < n; i++) {
            int a = scan.nextInt();
        }
        scan.close();
    }

    private static boolean runNian(int n) {
        if((n % 400 == 0)||(n % 4 == 0 && n % 100 != 0)){
            return true;
        }
        return false;
    }


}
