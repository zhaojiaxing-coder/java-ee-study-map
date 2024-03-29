package IO;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
public class IO_Demo7 {
    public static void main(String[] args) throws IOException {
//        InputStream inputStream = null;
//        try{
//            //创建对象就是打开文件的过程
//            inputStream = new FileInputStream("./test2.txt");
//        }finally {
//            //        关闭文件
//            inputStream.close();
//        }

        try(InputStream inputStream = new FileInputStream("./test2.txt")){
//            读文件
            inputStream.read();
        }


    }

}
