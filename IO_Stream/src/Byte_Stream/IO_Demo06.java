package Byte_Stream;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class IO_Demo06 {
    public static void main(String[] args) {
        try(InputStream inputStream = new FileInputStream("./text4.txt")){
//           使用 while 循环的目的是持续读取文件中的数据，直到文件末尾。
//           这是因为文件的大小通常是不确定的，可能比一次读取的缓冲区（buffer）要大，因此需要多次读取才能读取完整个文件。
            while (true){
                byte[] buffer = new byte[1024];
                int n = inputStream.read(buffer);
                if (n == -1){
                    break;
                }
                String s = new String(buffer,0,n);
                System.out.println(s);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
