public class 栈与队列 {


    /**
     * 20. 有效的括号
     * 力扣链接：<a href="https://leetcode.cn/problems/valid-parentheses/">20. 有效的括号</a>
     * 题型标签：栈、模拟
     * 核心思路：一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：入栈出栈时机、栈中元素含义、遍历结束后的补充结算。
     * Tips：先想谁最后进来、谁最先被结算。
     */
    public boolean isValid(String s) {
        return false;
    }


    /**
     * 32. 最长有效括号
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-valid-parentheses/">32. 最长有效括号</a>
     * 题型标签：栈、模拟
     * 核心思路：一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：入栈出栈时机、栈中元素含义、遍历结束后的补充结算。
     * Tips：先想谁最后进来、谁最先被结算。
     */
    public int longestValidParentheses(String s) {
        return 0;
    }


    public static class 题227_基本计算器II {
        /**
         * 227. 基本计算器 II
         * 力扣链接：<a href="https://leetcode.cn/problems/basic-calculator-ii/">227. 基本计算器 II</a>
         * 题型标签：栈、模拟
         * 核心思路：计算器题先把数字读取、多位数处理和符号结算这三件事拆开。没有括号时重点在优先级，有括号时重点在进入和退出括号时如何保存现场。
         * 面试关注点：入栈出栈时机、栈中元素含义、遍历结束后的补充结算。
         * Tips：先想谁最后进来、谁最先被结算。
         */
        public int calculate(String s) {
            return 0;
        }
    }


    /**
     * 739. 每日温度
     * 力扣链接：<a href="https://leetcode.cn/problems/daily-temperatures/">739. 每日温度</a>
     * 题型标签：栈、模拟
     * 核心思路：一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：入栈出栈时机、栈中元素含义、遍历结束后的补充结算。
     * Tips：先想谁最后进来、谁最先被结算。
     */
    public int[] dailyTemperatures(int[] temperatures) {
        return new int[0];
    }


    public static class 题224_基本计算器 {
        /**
         * 224. 基本计算器
         * 力扣链接：<a href="https://leetcode.cn/problems/basic-calculator/">224. 基本计算器</a>
         * 题型标签：栈、模拟
         * 核心思路：计算器题先把数字读取、多位数处理和符号结算这三件事拆开。没有括号时重点在优先级，有括号时重点在进入和退出括号时如何保存现场。
         * 面试关注点：入栈出栈时机、栈中元素含义、遍历结束后的补充结算。
         * Tips：先想谁最后进来、谁最先被结算。
         */
        public int calculate(String s) {
            return 0;
        }
    }


    /**
     * 402. 移掉K位数字
     * 力扣链接：<a href="https://leetcode.cn/problems/remove-k-digits/">402. 移掉K位数字</a>
     * 题型标签：栈、队列
     * 核心思路：移掉 K 位数字的最优策略是尽量让高位更小，所以一旦当前数字比栈顶更小且还允许删除，就要把栈顶弹掉。这个维护尽量递增前缀的思路是面试重点。
     * 面试关注点：入栈出栈时机、栈中元素含义、遍历结束后的补充结算。
     * Tips：先想谁最后进来、谁最先被结算。
     */
    public String removeKdigits(String num, int k) {
        return null;
    }


    /**
     * 678. 有效的括号字符串
     * 力扣链接：<a href="https://leetcode.cn/problems/valid-parenthesis-string/">678. 有效的括号字符串</a>
     * 题型标签：栈、模拟
     * 核心思路：一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：入栈出栈时机、栈中元素含义、遍历结束后的补充结算。
     * Tips：先想谁最后进来、谁最先被结算。
     */
    public boolean checkValidString(String s) {
        return false;
    }


    /**
     * 71. 简化路径
     * 力扣链接：<a href="https://leetcode.cn/problems/simplify-path/">71. 简化路径</a>
     * 题型标签：栈、模拟
     * 核心思路：一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：入栈出栈时机、栈中元素含义、遍历结束后的补充结算。
     * Tips：先想谁最后进来、谁最先被结算。
     */
    public String simplifyPath(String path) {
        return null;
    }


    /**
     * 84. 柱状图中最大的矩形
     * 力扣链接：<a href="https://leetcode.cn/problems/largest-rectangle-in-histogram/">84. 柱状图中最大的矩形</a>
     * 题型标签：栈、队列
     * 核心思路：柱状图最大矩形最自然的切入点是：每根柱子都想知道自己能向左右延伸多远。单调栈正好能在一次遍历里找到左右第一个更矮的位置。
     * 面试关注点：入栈出栈时机、栈中元素含义、遍历结束后的补充结算。
     * Tips：先想谁最后进来、谁最先被结算。
     */
    public int largestRectangleArea(int[] heights) {
        return 0;
    }


    /**
     * 85. 最大矩形
     * 力扣链接：<a href="https://leetcode.cn/problems/maximal-rectangle/">85. 最大矩形</a>
     * 题型标签：栈、队列
     * 核心思路：一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：入栈出栈时机、栈中元素含义、遍历结束后的补充结算。
     * Tips：先想谁最后进来、谁最先被结算。
     */
    public int maximalRectangle(char[][] matrix) {
        return 0;
    }


    /**
     * 394. 字符串解码
     * 力扣链接：<a href="https://leetcode.cn/problems/decode-string/">394. 字符串解码</a>
     * 题型标签：栈、队列
     * 核心思路：一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：入栈出栈时机、栈中元素含义、遍历结束后的补充结算。
     * Tips：先想谁最后进来、谁最先被结算。
     */
    public String decodeString(String s) {
        return null;
    }
}
