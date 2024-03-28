package IO;

import java.io.File;
import java.io.IOException;


public class IO_Demo1 {
    public static void main(String[] args) throws IOException {
        File file = new File("./test.txt");//相对路径  ./代表当前目录
//        File file = new File("D:/test/1/test.txt");//绝对路径
//        根据⽂件路径创建⼀个新的 File 实例，路径可以是绝对路径或者相对路径

        System.out.println("1 "+file.getParent());
//        返回 File 对象的⽗⽬录⽂件路径

        System.out.println("2 "+file.getName());
//        返回 FIle 对象的纯⽂件名称

        System.out.println("3 "+file.getPath());
//        返回 File 对象的⽂件路径

        System.out.println("4 "+file.getAbsolutePath());
//        返回 File 对象的绝对路径

        System.out.println("5 "+file.getCanonicalPath());
//        返回 File 对象的修饰过的绝对路径
    }
}
