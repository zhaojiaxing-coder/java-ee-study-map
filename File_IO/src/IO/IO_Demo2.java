package IO;

import java.io.File;
import java.io.IOException;

public class IO_Demo2 {
    public static void main(String[] args) throws IOException {
        File file = new File("./test.txt");
        System.out.println(file.exists());//判断是否存在
        System.out.println(file.isFile());//判断 file 对象是否是文件
        System.out.println(file.isDirectory());//判断 file 对象是否是目录

        boolean ret = file.createNewFile();// 返回为 true 则创建对象成功
//        创建成功之后 idea下就会有一个 test.txt 文档
        System.out.println("ret = "+ret);
    }
}
