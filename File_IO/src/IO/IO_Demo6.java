package IO;

import java.io.File;
import java.io.IOException;

public class IO_Demo6 {
    public static void main(String[] args) throws IOException {
        File src = new File("./test.txt");
        src.createNewFile();
        File desc = new File("./test2.txt");
        boolean b = src.renameTo(desc); //将src中的文件 重名为 desc的文件名
        System.out.println(b);

//        renameTo还可以起到移动文件的效果  在创建文件时修改路径即可
    }
}
