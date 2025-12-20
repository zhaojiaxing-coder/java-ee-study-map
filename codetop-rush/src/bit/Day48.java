package bit;

import java.io.*;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/12/20 18:54
 */
public class Day48 {
    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter out = new PrintWriter(System.out);

        in.nextToken();
        int n = (int) in.nval;
        in.nextToken();
        int m = (int) in.nval;

        long sumKnown = 0;
        // 累加已知分数
        for (int i = 0; i < n - m; i++) {
            in.nextToken();
            sumKnown += (int) in.nval;
        }

        // 最小和：隐藏的m个分数都取1；最大和：隐藏的m个分数都取5
        long sumMin = sumKnown + m * 1L;
        long sumMax = sumKnown + m * 5L;

        // 浮点除法计算平均分，并格式化输出（保留5位小数）
        double avgMin = (double) sumMin / n;
        double avgMax = (double) sumMax / n;
        out.printf("%.5f %.5f\n", avgMin, avgMax);

        out.close();
    }


}

