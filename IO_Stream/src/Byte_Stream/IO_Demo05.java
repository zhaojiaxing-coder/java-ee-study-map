package Byte_Stream;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/*
    * 字符流:   Reader       Writer
    * 字节流: InputStream OutputStream
*/
public class IO_Demo05 {
    public static void main(String[] args) throws IOException {
//        InputStream inputStream = null;
//        try {
////        打开文件
//            inputStream = new FileInputStream("./text4.txt");
//        } finally {
//            //        关闭文件
//            inputStream.close();
//        }


        try(InputStream inputStream = new FileInputStream("./text4.txt")){
//            此处为 try with resources 机制   实现了Closeable的类才能放进在try()里面 自动关闭资源

//            读文件  read
            while(true){
                // 一次读一个字节
//                int b = inputStream.read();
//                if (b == -1){
////                    说明此时读取完毕
//                    break;
//                }
//                System.out.printf("%x ",b);

//                一次性读取若干个字节
                byte[] buffer = new byte[1024];
                int n = inputStream.read(buffer);
                for (int i = 0; i < n; i++) {
                    System.out.printf("%x ",buffer[i]);
                }
            }
        }
    }
}
