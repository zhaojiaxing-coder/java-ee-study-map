package IO;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class IO_Demo9 {
    public static void main(String[] args) {
//         使用 OutputStream 来写文件
        try(OutputStream outputStream = new FileOutputStream("./test2.txt")){

        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
