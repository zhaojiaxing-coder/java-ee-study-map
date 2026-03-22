/**
 * 刷题定位：字符串扫描、切分、进位模拟与边界处理。
 * 本章刷题顺序：基础模拟 -> 进位与比较 -> 输入清洗 -> 边界处理 -> 贪心栈变体。
 */
public class 字符串 {

    // 基础模拟与比较

    /**
     * 14. 最长公共前缀
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-common-prefix/">14. 最长公共前缀</a>
     * 考察频率：81
     * 核心思路：这题最稳的切入点是把答案当成一个不断收缩的前缀。每比较一条新字符串，就把当前前缀缩到仍然匹配的位置，最后剩下的就是公共部分。
     * 面试关注点：最长公共前缀 这题面试里常追问空串、前导零、连续分隔符以及字符分类规则是否处理严谨，以及为什么当前写法能稳定达到题目要求的复杂度。
     * Tips：前缀题的套路就是“答案只会越来越短”。
     */
    public String longestCommonPrefix(String[] strs) {
        return null;
    }

    /**
     * 415. 字符串相加
     * 力扣链接：<a href="https://leetcode.cn/problems/add-strings/">415. 字符串相加</a>
     * 考察频率：232
     * 核心思路：这题本质就是把十进制竖式加法搬到字符串上做。双指针从末尾往前扫，每次处理当前位和进位，不需要真的转成大整数。
     * 面试关注点：双指针从哪一端开始、进位何时追加、不同长度字符串如何补位。
     * Tips：字符串竖式加法。
     */
    public String addStrings(String num1, String num2) {
        return null;
    }

    /**
     * 43. 字符串相乘
     * 力扣链接：<a href="https://leetcode.cn/problems/multiply-strings/">43. 字符串相乘</a>
     * 考察频率：123
     * 核心思路：这题本质就是把竖式乘法搬到数组里模拟。每一位乘积都会落到固定的两个位置，最后统一处理进位并清掉前导零。
     * 面试关注点：每一位乘积落在哪两个下标、进位传播顺序、前导零结果如何清理。
     * Tips：乘积落点先算位置，再统一处理进位。
     */
    public String multiply(String num1, String num2) {
        return null;
    }

    /**
     * 151. 翻转字符串里的单词
     * 力扣链接：<a href="https://leetcode.cn/problems/reverse-words-in-a-string/">151. 翻转字符串里的单词</a>
     * 考察频率：103
     * 核心思路：重点不是单纯 reverse，而是先统一多余空格，再按单词重组顺序。面试里常见写法是从后往前找单词，或者整体翻转后再局部翻转。
     * 面试关注点：连续空格压缩、前后空格处理、是否需要额外数组或 StringBuilder。
     * Tips：先清空格，再调单词顺序。
     */
    public String reverseWords(String s) {
        return null;
    }

    /**
     * 165. 比较版本号
     * 力扣链接：<a href="https://leetcode.cn/problems/compare-version-numbers/">165. 比较版本号</a>
     * 考察频率：153
     * 核心思路：版本号题先把每一段当成独立数字看待，而不是直接按字符串字典序比较。逐段解析、补零对齐后比较，就能自然处理前导零和段数不同。
     * 面试关注点：前导零是否影响比较、段数不同如何补零、超长数字段是否必须转整数。
     * Tips：按段比较，不按字符串整体比较。
     */
    public int compareVersion(String version1, String version2) {
        return 0;
    }

    /**
     * 8. 字符串转换整数 (atoi)
     * 力扣链接：<a href="https://leetcode.cn/problems/string-to-integer-atoi/">8. 字符串转换整数 (atoi)</a>
     * 考察频率：129
     * 核心思路：这题真正考的是边界处理：前导空格、正负号、非数字截断和 32 位溢出。先按字符流线性扫描，再在累积阶段做越界保护会更稳。
     * 面试关注点：空格、符号、非数字截断、溢出保护这四块边界是否都覆盖到了。
     * Tips：先过空格和符号，再一路做溢出保护。
     */
    public int myAtoi(String s) {
        return 0;
    }

    // 字符串进阶

    /**
     * 5. 最长回文子串
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-palindromic-substring/">5. 最长回文子串</a>
     * 考察频率：327
     * 核心思路：面试里最自然的切入点是枚举回文中心，再向两边扩展。这样既容易解释奇偶长度两种情况，也能把状态转移讲得比纯 DP 更直观。
     * 面试关注点：奇偶中心要不要分开写、边界越界如何收口、中心扩展和 DP 的取舍。
     * Tips：回文子串优先想中心扩展。
     */
    public String longestPalindrome(String s) {
        return null;
    }

    /**
     * 468. 验证IP地址
     * 力扣链接：<a href="https://leetcode.cn/problems/validate-ip-address/">468. 验证IP地址</a>
     * 考察频率：60
     * 核心思路：先判断是 IPv4 还是 IPv6 的候选格式，再分别校验每一段是否合法。面试里关键不是 split 本身，而是前导零、段数和十六进制字符范围。
     * 面试关注点：IPv4 与 IPv6 的分流规则、前导零是否合法、十六进制字符判定是否完整。
     * Tips：先分 IPv4 / IPv6，再逐段校验。
     */
    public String validIPAddress(String queryIP) {
        return null;
    }

    /**
     * 316. 去除重复字母
     * 力扣链接：<a href="https://leetcode.cn/problems/remove-duplicate-letters/">316. 去除重复字母</a>
     * 考察频率：24
     * 核心思路：去除重复字母的关键是既要字典序最小，又不能丢掉后面最后一次出现的字符。单调栈里只要栈顶字符更大、后面还会出现，就可以放心弹掉重来。
     * 面试关注点：弹栈条件是否同时满足“更大且后面还会出现”、visited 标记是否同步维护。
     * Tips：能弹就弹，但前提是后面还能遇到它。
     */
    public String removeDuplicateLetters(String s) {
        return null;
    }
}
