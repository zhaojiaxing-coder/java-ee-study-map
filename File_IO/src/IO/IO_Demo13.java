package IO;

import java.io.File;
import java.util.Scanner;

public class IO_Demo13 {
    public static void main(String[] args) {
/*//        查找硬盘上的文件位置
*   给定一个文件名,去指定的目录中进行搜索
*   找到文件名匹配的结果,并打印出完整的路径*/
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入要搜索的文件名: ");
        String fileName = scanner.next();
        System.out.println("请输入要搜索的目录: ");
        String rootPath = scanner.next();
        File rootFile = new File(rootPath);
        if (!rootFile.isDirectory()){
            System.out.println("输入的路径有误!");
            return ;
        }

        /* 有了要搜索的路径之后 就可以按照 递归 的方式来搜索
        *    知道了递归的起点,还需要知道要查询的文件名*/
        int a = 10;
    }
}
