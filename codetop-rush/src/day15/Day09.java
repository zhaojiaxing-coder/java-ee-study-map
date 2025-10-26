package day15;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/10/26 17:15
 */
public class Day09 {
    public int compareVersion(String version1, String version2) {
        String[] v1 = version1.split("\\."); // 转义
        String[] v2 = version2.split("\\."); // 转义
        int maxLen = Math.max(v1.length, v2.length);
        for (int i = 0; i < maxLen; i++) {
            int n1 = i < v1.length ? Integer.parseInt(v1[i]) : 0;
            int n2 = i < v2.length ? Integer.parseInt(v2[i]) : 0;
            if (n1 > n2) {
                return 1;
            } else if (n2 > n1) {
                return -1;
            }
        }
        return 0;
    }
}

