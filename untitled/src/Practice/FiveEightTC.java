package Practice;

public class FiveEightTC {
    /*每组分三人多两人
    * 每组分五人 多四人
    * 每组分七 人 多六人
    * 每组分九人 多余八人
    * 11人正好*/
    public static void main(String[] args) {
        int number = 11; // 从11开始，因为最后一个条件是11的倍数
        while (true) { // 开始无限循环，直到找到解
            if ((number % 3 == 2) && (number % 5 == 4) && (number % 7 == 6) && (number % 9 == 8)) {
                // 如果找到满足所有条件的数，打印结果并退出循环
                System.out.println("The number is: " + number);
                break;
            }
            number += 11; // 以11的倍数递增，因为最后一个条件是11的倍数
        }
    }
}
