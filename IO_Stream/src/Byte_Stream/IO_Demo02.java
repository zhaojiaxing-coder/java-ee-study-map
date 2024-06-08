package Byte_Stream;

import java.io.File;
import java.util.Arrays;

public class IO_Demo02 {
    public static void main(String[] args) {
        File file = new File("."); // 表示当前目录
        File[] files = file.listFiles();
        System.out.println(Arrays.toString(files));
    }
}
