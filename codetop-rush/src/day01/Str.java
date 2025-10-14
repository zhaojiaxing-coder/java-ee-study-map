package day01;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * @author ZJX
 * @version 1.0
 * @descption  输入以字符串为主（如空格分隔的字符串、含特殊字符）
 * @since 2025/10/14 20:55
 */
public class Str {
    public static void main(String[] args) throws IOException {
        // 字符串输入专用：按行读取后分割
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        String line;
        // 循环处理每行输入（直到 EOF）
        while ((line = br.readLine()) != null) {
            // 处理空行（部分题目可能有）
            if (line.isEmpty()) {
                out.println();
                continue;
            }
            // 按空格分割字符串（根据题目要求调整分隔符，如逗号、制表符）
            String[] parts = line.split(" ");

            // 算法逻辑：例如输出字符串反转
            for (String s : parts) {
                out.print(new StringBuilder(s).reverse() + " ");
            }
            out.println();
        }

        out.close();
    }
}

