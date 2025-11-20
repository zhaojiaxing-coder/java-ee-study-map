package bit;

import java.io.*;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/11/20 21:33
 */
public class Day29 {
    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter out = new PrintWriter(System.out);
        in.nextToken();
        int T = (int) in.nval;
        while (T-- > 0) {
            in.nextToken();
            int H = (int) in.nval;
            int count = 1;
            int sum = 1;
            int pre = 1;
            while (sum != H) {
                int remain = H - sum;
                int doublePre = 2 * pre;
                if (remain >= doublePre && remain % doublePre == 0) {
                    sum += doublePre;
                    pre = doublePre;
                } else {
                    sum += pre;
                }
            }
            out.println(count);
        }
        out.close();
    }
}

