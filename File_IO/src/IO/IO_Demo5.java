package IO;

import java.io.File;

public class IO_Demo5 {
    public static void main(String[] args) {
        File file = new File("./aaa/bbb/ccc");

//        boolean ret = file.mkdir();  // 创建目录
        boolean ret = file.mkdirs(); //创建多级目录
//        mk-> make  dir-> directory(目录)
        System.out.println(ret);


    }
}
