public class 字符串 {


    /**
     * 5. 最长回文子串
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-palindromic-substring/">5. 最长回文子串</a>
     * 题型标签：字符串、中心扩展
     * 核心思路：面试里最自然的切入点是枚举回文中心，再向两边扩展。这样既容易解释奇偶长度两种情况，也能把状态转移讲得比纯 DP 更直观。
     * 面试关注点：空串、前导零、连续分隔符以及字符分类规则是否处理严谨。
     * Tips：字符串题先把输入格式统一处理。
     */
    public String longestPalindrome(String s) {
        return null;
    }


    /**
     * 415. 字符串相加
     * 力扣链接：<a href="https://leetcode.cn/problems/add-strings/">415. 字符串相加</a>
     * 题型标签：字符串、模拟、进位处理
     * 核心思路：这题本质就是把十进制竖式加法搬到字符串上做。双指针从末尾往前扫，每次处理当前位和进位，不需要真的转成大整数。
     * 面试关注点：空串、前导零、连续分隔符以及字符分类规则是否处理严谨。
     * Tips：字符串题先把输入格式统一处理。
     */
    public String addStrings(String num1, String num2) {
        return null;
    }


    /**
     * 151. 翻转字符串里的单词
     * 力扣链接：<a href="https://leetcode.cn/problems/reverse-words-in-a-string/">151. 翻转字符串里的单词</a>
     * 题型标签：字符串、双指针、模拟
     * 核心思路：重点不是单纯 reverse，而是先统一多余空格，再按单词重组顺序。面试里常见写法是从后往前找单词，或者整体翻转后再局部翻转。
     * 面试关注点：空串、前导零、连续分隔符以及字符分类规则是否处理严谨。
     * Tips：字符串题先把输入格式统一处理。
     */
    public String reverseWords(String s) {
        return null;
    }


    /**
     * 14. 最长公共前缀
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-common-prefix/">14. 最长公共前缀</a>
     * 题型标签：字符串、模拟
     * 核心思路：先判断字符串是按字符流顺序扫描，还是按片段切分比较。把空格、前导零、分隔符这些边界统一后，再用模拟、双指针或栈推进。
     * 面试关注点：空串、前导零、连续分隔符以及字符分类规则是否处理严谨。
     * Tips：字符串题先把输入格式统一处理。
     */
    public String longestCommonPrefix(String[] strs) {
        return null;
    }


    /**
     * 165. 比较版本号
     * 力扣链接：<a href="https://leetcode.cn/problems/compare-version-numbers/">165. 比较版本号</a>
     * 题型标签：字符串、分割、模拟
     * 核心思路：版本号题先把每一段当成独立数字看待，而不是直接按字符串字典序比较。逐段解析、补零对齐后比较，就能自然处理前导零和段数不同。
     * 面试关注点：空串、前导零、连续分隔符以及字符分类规则是否处理严谨。
     * Tips：字符串题先把输入格式统一处理。
     */
    public int compareVersion(String version1, String version2) {
        return 0;
    }


    /**
     * 43. 字符串相乘
     * 力扣链接：<a href="https://leetcode.cn/problems/multiply-strings/">43. 字符串相乘</a>
     * 题型标签：字符串、模拟、进位处理
     * 核心思路：先判断字符串是按字符流顺序扫描，还是按片段切分比较。把空格、前导零、分隔符这些边界统一后，再用模拟、双指针或栈推进。
     * 面试关注点：空串、前导零、连续分隔符以及字符分类规则是否处理严谨。
     * Tips：字符串题先把输入格式统一处理。
     */
    public String multiply(String num1, String num2) {
        return null;
    }


    /**
     * 8. 字符串转换整数 (atoi)
     * 力扣链接：<a href="https://leetcode.cn/problems/string-to-integer-atoi/">8. 字符串转换整数 (atoi)</a>
     * 题型标签：字符串、模拟、边界处理
     * 核心思路：这题真正考的是边界处理：前导空格、正负号、非数字截断和 32 位溢出。先按字符流线性扫描，再在累积阶段做越界保护会更稳。
     * 面试关注点：空串、前导零、连续分隔符以及字符分类规则是否处理严谨。
     * Tips：字符串题先把输入格式统一处理。
     */
    public int myAtoi(String s) {
        return 0;
    }


    /**
     * 468. 验证IP地址
     * 力扣链接：<a href="https://leetcode.cn/problems/validate-ip-address/">468. 验证IP地址</a>
     * 题型标签：字符串、模拟、分类讨论
     * 核心思路：先判断是 IPv4 还是 IPv6 的候选格式，再分别校验每一段是否合法。面试里关键不是 split 本身，而是前导零、段数和十六进制字符范围。
     * 面试关注点：空串、前导零、连续分隔符以及字符分类规则是否处理严谨。
     * Tips：字符串题先把输入格式统一处理。
     */
    public String validIPAddress(String queryIP) {
        return null;
    }


    /**
     * 316. 去除重复字母
     * 力扣链接：<a href="https://leetcode.cn/problems/remove-duplicate-letters/">316. 去除重复字母</a>
     * 题型标签：字符串、模拟
     * 核心思路：去除重复字母的关键是既要字典序最小，又不能丢掉后面最后一次出现的字符。单调栈里只要栈顶字符更大、后面还会出现，就可以放心弹掉重来。
     * 面试关注点：空串、前导零、连续分隔符以及字符分类规则是否处理严谨。
     * Tips：字符串题先把输入格式统一处理。
     */
    public String removeDuplicateLetters(String s) {
        return null;
    }
}
