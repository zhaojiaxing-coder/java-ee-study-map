package day01;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * @author ZJX
 * @version 1.0
 * @descption  混合输入（数字 + 字符串）
 * @since 2025/10/14 20:57
 */
public class Mix {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        // 例如：第一行是数字 n，接下来 n 行是字符串
        int n = Integer.parseInt(br.readLine()); // 先读数字
        for (int i = 0; i < n; i++) {
            String s = br.readLine(); // 再读字符串
            out.println(s.length()); // 输出字符串长度
        }

        out.close();
    }
}

