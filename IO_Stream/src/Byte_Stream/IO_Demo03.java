package Byte_Stream;

import java.io.File;

public class IO_Demo03 {
    public static void main(String[] args) {
        File file = new File("./aaa/bbb");  // 先创建好路径
        boolean mkdir = file.mkdir();
        System.out.println(mkdir);

        boolean delete = file.delete();
        System.out.println(delete);

    }
}
