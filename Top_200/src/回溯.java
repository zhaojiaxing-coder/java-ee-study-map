import java.util.*;

/**
 * 刷题定位：子集、排列、组合和棋盘搜索的回溯模板。
 * 本章刷题顺序：子集母题 -> 排列 -> 组合 -> 字符串切分 -> 棋盘/高难搜索。
 */
public class 回溯 {

    /**
     * 78. 子集
     * 力扣链接：<a href="https://leetcode.cn/problems/subsets/">78. 子集</a>
     * 核心思路：子集 这题可以从“回溯”里的常见套路切入。先定义一层递归代表什么选择，再把路径、可选集合和终止条件讲清楚。真正拉开差距的是剪枝和去重：什么时候可以提前停，什么时候必须继续试。
     * 面试关注点：子集 的面试重点在于递归树怎么定义、哪些分支可以剪掉、以及去重或回溯撤销写在什么位置。
     * Tips：子集 的记忆点：路径、选择、结束条件三件事先说清。
     */
    public List<List<Integer>> subsets(int[] nums) {
        return null;
    }

    /**
     * 46. 全排列
     * 力扣链接：<a href="https://leetcode.cn/problems/permutations/">46. 全排列</a>
     * 核心思路：全排列 这题可以从“回溯”里的常见套路切入。先定义一层递归代表什么选择，再把路径、可选集合和终止条件讲清楚。真正拉开差距的是剪枝和去重：什么时候可以提前停，什么时候必须继续试。
     * 面试关注点：全排列 的面试重点在于递归树怎么定义、哪些分支可以剪掉、以及去重或回溯撤销写在什么位置。
     * Tips：全排列 的记忆点：路径、选择、结束条件三件事先说清。
     */
    public List<List<Integer>> permute(int[] nums) {
        return null;
    }

    /**
     * 47. 全排列 II
     * 力扣链接：<a href="https://leetcode.cn/problems/permutations-ii/">47. 全排列 II</a>
     * 核心思路：全排列 II 这题可以从“回溯”里的常见套路切入。先定义一层递归代表什么选择，再把路径、可选集合和终止条件讲清楚。真正拉开差距的是剪枝和去重：什么时候可以提前停，什么时候必须继续试。
     * 面试关注点：全排列 II 的面试重点在于递归树怎么定义、哪些分支可以剪掉、以及去重或回溯撤销写在什么位置。
     * Tips：全排列 II 的记忆点：路径、选择、结束条件三件事先说清。
     */
    public List<List<Integer>> permuteUnique(int[] nums) {
        return null;
    }

    /**
     * 39. 组合总和
     * 力扣链接：<a href="https://leetcode.cn/problems/combination-sum/">39. 组合总和</a>
     * 核心思路：组合总和 这题可以从“回溯”里的常见套路切入。先定义一层递归代表什么选择，再把路径、可选集合和终止条件讲清楚。真正拉开差距的是剪枝和去重：什么时候可以提前停，什么时候必须继续试。
     * 面试关注点：组合总和 的面试重点在于递归树怎么定义、哪些分支可以剪掉、以及去重或回溯撤销写在什么位置。
     * Tips：组合总和 的记忆点：路径、选择、结束条件三件事先说清。
     */
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        return null;
    }

    /**
     * 40. 组合总和 II
     * 力扣链接：<a href="https://leetcode.cn/problems/combination-sum-ii/">40. 组合总和 II</a>
     * 核心思路：组合总和 II 这题可以从“回溯”里的常见套路切入。先定义一层递归代表什么选择，再把路径、可选集合和终止条件讲清楚。真正拉开差距的是剪枝和去重：什么时候可以提前停，什么时候必须继续试。
     * 面试关注点：组合总和 II 的面试重点在于递归树怎么定义、哪些分支可以剪掉、以及去重或回溯撤销写在什么位置。
     * Tips：组合总和 II 的记忆点：路径、选择、结束条件三件事先说清。
     */
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        return null;
    }

    /**
     * 22. 括号生成
     * 力扣链接：<a href="https://leetcode.cn/problems/generate-parentheses/">22. 括号生成</a>
     * 核心思路：括号生成 这题可以从“回溯”里的常见套路切入。先定义一层递归代表什么选择，再把路径、可选集合和终止条件讲清楚。真正拉开差距的是剪枝和去重：什么时候可以提前停，什么时候必须继续试。
     * 面试关注点：括号生成 的面试重点在于递归树怎么定义、哪些分支可以剪掉、以及去重或回溯撤销写在什么位置。
     * Tips：括号生成 的记忆点：路径、选择、结束条件三件事先说清。
     */
    public List<String> generateParenthesis(int n) {
        return null;
    }

    /**
     * 93. 复原IP地址
     * 力扣链接：<a href="https://leetcode.cn/problems/restore-ip-addresses/">93. 复原IP地址</a>
     * 核心思路：复原IP地址 这题可以从“回溯”里的常见套路切入。先定义一层递归代表什么选择，再把路径、可选集合和终止条件讲清楚。真正拉开差距的是剪枝和去重：什么时候可以提前停，什么时候必须继续试。
     * 面试关注点：复原IP地址 的面试重点在于递归树怎么定义、哪些分支可以剪掉、以及去重或回溯撤销写在什么位置。
     * Tips：复原IP地址 的记忆点：路径、选择、结束条件三件事先说清。
     */
    public List<String> restoreIpAddresses(String s) {
        return null;
    }

    /**
     * 79. 单词搜索
     * 力扣链接：<a href="https://leetcode.cn/problems/word-search/">79. 单词搜索</a>
     * 核心思路：单词搜索 这题可以从“回溯”里的常见套路切入。先定义一层递归代表什么选择，再把路径、可选集合和终止条件讲清楚。真正拉开差距的是剪枝和去重：什么时候可以提前停，什么时候必须继续试。
     * 面试关注点：单词搜索 的面试重点在于递归树怎么定义、哪些分支可以剪掉、以及去重或回溯撤销写在什么位置。
     * Tips：单词搜索 的记忆点：路径、选择、结束条件三件事先说清。
     */
    public boolean exist(char[][] board, String word) {
        return false;
    }

    /**
     * 51. N皇后
     * 力扣链接：<a href="https://leetcode.cn/problems/n-queens/">51. N皇后</a>
     * 核心思路：N皇后 这题可以从“回溯”里的常见套路切入。先定义一层递归代表什么选择，再把路径、可选集合和终止条件讲清楚。真正拉开差距的是剪枝和去重：什么时候可以提前停，什么时候必须继续试。
     * 面试关注点：N皇后 的面试重点在于递归树怎么定义、哪些分支可以剪掉、以及去重或回溯撤销写在什么位置。
     * Tips：N皇后 的记忆点：路径、选择、结束条件三件事先说清。
     */
    public List<List<String>> solveNQueens(int n) {
        return null;
    }

    /**
     * 679. 24 点游戏
     * 力扣链接：<a href="https://leetcode.cn/problems/24-game/">679. 24 点游戏</a>
     * 核心思路：24 点游戏 这题可以从“回溯”里的常见套路切入。先定义一层递归代表什么选择，再把路径、可选集合和终止条件讲清楚。真正拉开差距的是剪枝和去重：什么时候可以提前停，什么时候必须继续试。
     * 面试关注点：24 点游戏 的面试重点在于递归树怎么定义、哪些分支可以剪掉、以及去重或回溯撤销写在什么位置。
     * Tips：24 点游戏 的记忆点：路径、选择、结束条件三件事先说清。
     */
    public boolean judgePoint24(int[] cards) {
        return false;
    }
}
