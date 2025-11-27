package bit;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/11/26 20:38
 */
public class Day33 {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> ret = new ArrayList<>();
        ret.add(intervals[0]);
        int end = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= end) {
                end = Math.max(end, intervals[i][1]);
                ret.get(ret.size() - 1)[1] = end;
            } else {
                end = intervals[i][1];
                ret.add(intervals[i]);
            }
        }
        return ret.toArray(new int[ret.size()][2]);
    }

    public String longestPalindrome(String s) {
        int n = s.length();
        int len = 0, begin = 0;
        for (int i = 0; i < n; i++) {
            int left = i, right = i;
            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }
            if (right - left - 1 > len) {
                len = right - left - 1;
                begin = left + 1;
            }
        }
        for (int i = 0; i < n; i++) {
            int left = i, right = i + 1;
            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }
            if (right - left - 1 > len) {
                len = right - left - 1;
                begin = left + 1;
            }
        }
        return s.substring(begin, begin + len);
    }
}

