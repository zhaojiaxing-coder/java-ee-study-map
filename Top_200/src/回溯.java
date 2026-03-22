import java.util.*;

/**
 * 刷题定位：子集、排列、组合和棋盘搜索的回溯模板。
 * 本章刷题顺序：子集母题 -> 排列 -> 组合 -> 字符串切分 -> 棋盘/高难搜索。
 */
public class 回溯 {

    // 枚举型回溯

    /**
     * 78. 子集
     * 力扣链接：<a href="https://leetcode.cn/problems/subsets/">78. 子集</a>
     * 考察频率：104
     * 核心思路：子集题最适合练回溯里的“选或不选”视角。每一层决定一个元素要不要放进当前路径，因此答案天然覆盖所有组合状态。
     * 面试关注点：每层递归对应的是起点还是某个元素的取舍、空集是否自然进入答案、如何保证不会重复选择前面的数。
     * Tips：子集题最适合练“从当前位置往后选”。
     */
    public List<List<Integer>> subsets(int[] nums) {
        return null;
    }

    /**
     * 46. 全排列
     * 力扣链接：<a href="https://leetcode.cn/problems/permutations/">46. 全排列</a>
     * 考察频率：290
     * 核心思路：排列题和子集不同，重点在于“当前位置填谁”。因此面试里通常用 visited 数组记录哪些数已经被放进当前排列。
     * 面试关注点：visited 的语义、每层为什么要从全部元素里选、回溯撤销时机是否写对。
     * Tips：排列题的关键是 visited。
     */
    public List<List<Integer>> permute(int[] nums) {
        return null;
    }

    /**
     * 47. 全排列 II
     * 力扣链接：<a href="https://leetcode.cn/problems/permutations-ii/">47. 全排列 II</a>
     * 考察频率：56
     * 核心思路：这题比全排列多了去重要求，所以排序后配合 visited 使用最稳。只有当前数和前一个数相同且前一个还没用过时，才需要剪枝跳过。
     * 面试关注点：排序后同层去重条件为什么是“前一个没用过”、去重逻辑写错时会丢答案还是重复答案。
     * Tips：全排列去重要记住“同层去重，前一个没用过才跳”。
     */
    public List<List<Integer>> permuteUnique(int[] nums) {
        return null;
    }

    // 组合与切分

    /**
     * 39. 组合总和
     * 力扣链接：<a href="https://leetcode.cn/problems/combination-sum/">39. 组合总和</a>
     * 考察频率：91
     * 核心思路：组合总和的回溯树重点在于同一个数可以重复使用，所以递归继续向下时下标不用后移。排序后还能配合剩余和做提前剪枝。
     * 面试关注点：同一个数可重复使用时下标是否后移、排序后剩余和剪枝放在哪里最有效。
     * Tips：能重复选，下标不后移。
     */
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        return null;
    }

    /**
     * 40. 组合总和 II
     * 力扣链接：<a href="https://leetcode.cn/problems/combination-sum-ii/">40. 组合总和 II</a>
     * 考察频率：55
     * 核心思路：这题和组合总和的区别在于每个数只能用一次，且结果不能重复。面试里要把“同层去重”和“下层可继续递归”的边界区分清楚。
     * 面试关注点：同层去重和树枝继续递归的边界、每个数只能用一次时下标如何推进。
     * Tips：不能重复选，下标必须后移，同层还要去重。
     */
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        return null;
    }

    /**
     * 22. 括号生成
     * 力扣链接：<a href="https://leetcode.cn/problems/generate-parentheses/">22. 括号生成</a>
     * 考察频率：143
     * 核心思路：括号生成的关键是始终维护一个合法前缀。左括号数量没用满就能放左括号，右括号数量只有小于左括号时才允许加入。
     * 面试关注点：左括号和右括号数量约束是否始终合法、什么时候加入答案、有没有生成无效前缀的可能。
     * Tips：任何时刻右括号数量都不能超过左括号。
     */
    public List<String> generateParenthesis(int n) {
        return null;
    }

    /**
     * 93. 复原IP地址
     * 力扣链接：<a href="https://leetcode.cn/problems/restore-ip-addresses/">93. 复原IP地址</a>
     * 考察频率：177
     * 核心思路：这题适合按段回溯。每次切出 1 到 3 位作为一段，同时检查前导零和数值范围，段数凑够 4 且字符串刚好用完时才是合法答案。
     * 面试关注点：每段长度和数值范围怎么剪枝、前导零是否合法、段数和剩余字符数是否匹配。
     * Tips：IP 题按段切，先卡前导零和 255。
     */
    public List<String> restoreIpAddresses(String s) {
        return null;
    }

    // 搜索型回溯

    /**
     * 79. 单词搜索
     * 力扣链接：<a href="https://leetcode.cn/problems/word-search/">79. 单词搜索</a>
     * 考察频率：60
     * 核心思路：棋盘搜索题的本质是带访问标记的 DFS。每走一步都必须同步校验字符、标记已用格子，并在回溯返回时把状态恢复。
     * 面试关注点：访问标记恢复时机、是否允许走回头路、起点枚举和深搜终止条件怎么配合。
     * Tips：棋盘回溯一定记得恢复现场。
     */
    public boolean exist(char[][] board, String word) {
        return false;
    }

    /**
     * 51. N皇后
     * 力扣链接：<a href="https://leetcode.cn/problems/n-queens/">51. N皇后</a>
     * 考察频率：25
     * 核心思路：N 皇后最重要的是把约束检查降到 O(1)。列、主对角线和副对角线只要事先做好占用标记，每层就能快速判断当前位置能不能放皇后。
     * 面试关注点：列和两条对角线的冲突检测是否做到 O(1)、行递归和列枚举的边界是否清晰。
     * Tips：N 皇后核心是列和两条对角线占用表。
     */
    public List<List<String>> solveNQueens(int n) {
        return null;
    }

    /**
     * 679. 24 点游戏
     * 力扣链接：<a href="https://leetcode.cn/problems/24-game/">679. 24 点游戏</a>
     * 考察频率：29
     * 核心思路：这题不是固定顺序算表达式，而是每次从当前数字集合里任取两个数做四则运算，再把新结果放回去继续搜。关键是要处理浮点误差和交换律。
     * 面试关注点：浮点误差阈值怎么设、加乘交换律能否剪枝、除法时如何避开 0。
     * Tips：每次拿两个数算出新结果，再把问题规模缩成 n-1。
     */
    public boolean judgePoint24(int[] cards) {
        return false;
    }
}
