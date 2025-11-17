package bitInterview;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/11/17 14:51
 */
public class Day37 {
    public String longestWord(String[] words) {
        Set<String> wordSet = new HashSet<>();
        for (String word : words) {
            wordSet.add(word);
        }
        Arrays.sort(words, (a, b) -> {
            if (a.length() != b.length()) {
                return b.length() - a.length();
            } else {
                return a.compareTo(b);
            }
        });
        for (String word : words) {
            boolean valid = true;
            for (int i = 1; i < word.length(); i++) {
                String prefix = word.substring(0, i);
                if (!wordSet.contains(prefix)) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                return word;
            }
        }
        return "";
    }

    public boolean canPartition(int[] nums) {
        int max = 0;
        int sum = 0;
        for (int n : nums) {
            sum += n;
            if (n > max) {
                max = n;
            }
        }
        if (sum % 2 == 1) {
            return false;
        }
        int target = sum / 2;
        if (max > target) {
            return false;
        }
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int n : nums) {
            for (int i = target; i >= n; i--) {
                dp[i] = dp[i] || dp[i - n];
            }
        }
        return dp[target];
    }


}

