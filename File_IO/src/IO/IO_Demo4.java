package IO;

import java.io.File;
import java.util.Arrays;

public class IO_Demo4 {
    public static void main(String[] args) {
        File file = new File(".");// 表示当前目录
        String[] files = file.list();
        System.out.println(Arrays.toString(files));
    }
}
