/**
 * 刷题定位：括号、表达式、单调栈和路径回退类题目。
 * 本章刷题顺序：基础栈匹配 -> 路径/解码模拟 -> 计算器 -> 单调栈 -> 复杂括号题。
 */
public class 栈与队列 {

    /**
     * 20. 有效的括号
     * 力扣链接：<a href="https://leetcode.cn/problems/valid-parentheses/">20. 有效的括号</a>
     * 核心思路：有效的括号 这题可以从“栈与队列”里的常见套路切入。一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：栈空时的异常分支、括号映射关系、遍历结束后栈是否必须清空。
     * Tips：括号题先想栈。
     */
    public boolean isValid(String s) {
        return false;
    }

    /**
     * 71. 简化路径
     * 力扣链接：<a href="https://leetcode.cn/problems/simplify-path/">71. 简化路径</a>
     * 核心思路：简化路径 这题可以从“栈与队列”里的常见套路切入。一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：`.` 和 `..` 的处理优先级、连续斜杠压缩、根目录继续回退时怎么处理。
     * Tips：路径题看见 `..` 就想到回退栈。
     */
    public String simplifyPath(String path) {
        return null;
    }

    /**
     * 394. 字符串解码
     * 力扣链接：<a href="https://leetcode.cn/problems/decode-string/">394. 字符串解码</a>
     * 核心思路：字符串解码 这题可以从“栈与队列”里的常见套路切入。一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：数字倍数与括号内容如何配对、嵌套层级怎么回退、多位数字如何连续读取。
     * Tips：数字和括号配对，出栈时再展开。
     */
    public String decodeString(String s) {
        return null;
    }

    public static class 题227_基本计算器II {
        /**
         * 227. 基本计算器 II
         * 力扣链接：<a href="https://leetcode.cn/problems/basic-calculator-ii/">227. 基本计算器 II</a>
         * 核心思路：计算器题先把数字读取、多位数处理和符号结算这三件事拆开。没有括号时重点在优先级，有括号时重点在进入和退出括号时如何保存现场。
         * 面试关注点：多位数读取、正负号处理、乘除优先级或括号现场保存这几个环节是否拆清楚。
         * Tips：先把数字读取和符号结算拆开。
         */
        public int calculate(String s) {
            return 0;
        }
    }

    public static class 题224_基本计算器 {
        /**
         * 224. 基本计算器
         * 力扣链接：<a href="https://leetcode.cn/problems/basic-calculator/">224. 基本计算器</a>
         * 核心思路：计算器题先把数字读取、多位数处理和符号结算这三件事拆开。没有括号时重点在优先级，有括号时重点在进入和退出括号时如何保存现场。
         * 面试关注点：多位数读取、正负号处理、乘除优先级或括号现场保存这几个环节是否拆清楚。
         * Tips：先把数字读取和符号结算拆开。
         */
        public int calculate(String s) {
            return 0;
        }
    }

    /**
     * 739. 每日温度
     * 力扣链接：<a href="https://leetcode.cn/problems/daily-temperatures/">739. 每日温度</a>
     * 核心思路：每日温度 这题可以从“栈与队列”里的常见套路切入。一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：单调栈维护的是哪种趋势、出栈时如何结算答案、没有更高温度时的默认值。
     * Tips：单调栈存的是“还没被解答的下标”。
     */
    public int[] dailyTemperatures(int[] temperatures) {
        return new int[0];
    }

    /**
     * 402. 移掉K位数字
     * 力扣链接：<a href="https://leetcode.cn/problems/remove-k-digits/">402. 移掉K位数字</a>
     * 核心思路：移掉 K 位数字的最优策略是尽量让高位更小，所以一旦当前数字比栈顶更小且还允许删除，就要把栈顶弹掉。这个维护尽量递增前缀的思路是面试重点。
     * 面试关注点：删除次数耗尽后的尾部处理、前导零清理、单调栈弹出条件是否正确。
     * Tips：高位越小越值钱。
     */
    public String removeKdigits(String num, int k) {
        return null;
    }

    /**
     * 84. 柱状图中最大的矩形
     * 力扣链接：<a href="https://leetcode.cn/problems/largest-rectangle-in-histogram/">84. 柱状图中最大的矩形</a>
     * 核心思路：柱状图最大矩形最自然的切入点是：每根柱子都想知道自己能向左右延伸多远。单调栈正好能在一次遍历里找到左右第一个更矮的位置。
     * 面试关注点：栈里存下标的原因、每次出栈的宽度计算、遍历结束后的清栈补算。
     * Tips：每根柱子都在出栈时结算一次最大面积。
     */
    public int largestRectangleArea(int[] heights) {
        return 0;
    }

    /**
     * 85. 最大矩形
     * 力扣链接：<a href="https://leetcode.cn/problems/maximal-rectangle/">85. 最大矩形</a>
     * 核心思路：最大矩形 这题可以从“栈与队列”里的常见套路切入。一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：如何把每一行压成柱状图、高度数组更新顺序、与 84 题的连接是否说清。
     * Tips：先把二维题压成一排一排柱状图。
     */
    public int maximalRectangle(char[][] matrix) {
        return 0;
    }

    /**
     * 678. 有效的括号字符串
     * 力扣链接：<a href="https://leetcode.cn/problems/valid-parenthesis-string/">678. 有效的括号字符串</a>
     * 核心思路：有效的括号字符串 这题可以从“栈与队列”里的常见套路切入。一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：星号三种角色如何统一管理、贪心上下界何时失效、全程是否可能出现负下界。
     * Tips：把左括号数量维护成一个区间。
     */
    public boolean checkValidString(String s) {
        return false;
    }

    /**
     * 32. 最长有效括号
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-valid-parentheses/">32. 最长有效括号</a>
     * 核心思路：最长有效括号 这题可以从“栈与队列”里的常见套路切入。一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。
     * 面试关注点：栈里该存什么、哨兵位为什么必要、连续合法段如何衔接。
     * Tips：无效位置常常要当哨兵。
     */
    public int longestValidParentheses(String s) {
        return 0;
    }
}
