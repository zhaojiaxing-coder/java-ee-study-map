import pathlib
import re
from collections import OrderedDict, Counter

ROOT = pathlib.Path(r"D:\Program Files\Git_JavaEE_Code\java-ee_-test_-code\Top_200")
QPATH = pathlib.Path(r"D:\Program Files\Git_JavaEE_Code\java-ee_-test_-code\codetop-rush\questions.md")
SRC = ROOT / "src"
OUTPUT = ROOT / "生成结果.md"

QUESTIONS = []
for raw in QPATH.read_text(encoding="utf-8").splitlines()[7:208]:
    line = raw.strip()
    if not line.startswith("* "):
        continue
    qid = int(line[2:line.index('.')])
    if "【补充题】" in line:
        title = line[line.index('.') + 2: line.index('（考频：')]
        freq = int(line.split('（考频：')[1].split('）')[0])
        QUESTIONS.append({"id": qid, "title": title, "url": None, "freq": freq, "type": "supplement"})
    else:
        match = re.match(r"\*\s+(\d+)\.\s+\[(.*?)\]\((https?://.*?)\)（考频：(\d+)）$", line)
        if not match:
            raise ValueError(f"parse failed: {line}")
        QUESTIONS.append({
            "id": qid,
            "title": match.group(2),
            "url": match.group(3),
            "freq": int(match.group(4)),
            "type": "leetcode",
        })
QMAP = {q['id']: q for q in QUESTIONS}
ALL_IDS = [q['id'] for q in QUESTIONS]

EXISTING = OrderedDict([
    ("链表", [206, 21, 2, 83, 82, 19, 100294, 160, 141, 142, 92, 24, 61, 328, 25, 143, 234, 138, 23, 148, 445, 100188, 99990001]),
    ("哈希表", [1, 349, 442, 169, 100310, 128, 560]),
])

CHAPTERS = OrderedDict([
    ("数组与双指针", [
        {"id": 125, "signature": "public boolean isPalindrome(String s)"},
        {"id": 88, "signature": "public void merge(int[] nums1, int m, int[] nums2, int n)"},
        {"id": 26, "signature": "public int removeDuplicates(int[] nums)"},
        {"id": 283, "signature": "public void moveZeroes(int[] nums)"},
        {"id": 100291, "signature": "public int[] exchange(int[] nums)"},
        {"id": 75, "signature": "public void sortColors(int[] nums)"},
        {"id": 11, "signature": "public int maxArea(int[] height)"},
        {"id": 15, "signature": "public List<List<Integer>> threeSum(int[] nums)"},
        {"id": 16, "signature": "public int threeSumClosest(int[] nums, int target)"},
        {"id": 611, "signature": "public int triangleNumber(int[] nums)"},
        {"id": 189, "signature": "public void rotate(int[] nums, int k)"},
        {"id": 31, "signature": "public void nextPermutation(int[] nums)"},
        {"id": 42, "signature": "public int trap(int[] height)"},
        {"id": 41, "signature": "public int firstMissingPositive(int[] nums)"},
    ]),
    ("滑动窗口", [
        {"id": 3, "signature": "public int lengthOfLongestSubstring(String s)"},
        {"id": 209, "signature": "public int minSubArrayLen(int target, int[] nums)"},
        {"id": 1046, "signature": "public int longestOnes(int[] nums, int k)"},
        {"id": 76, "signature": "public String minWindow(String s, String t)"},
        {"id": 239, "signature": "public int[] maxSlidingWindow(int[] nums, int k)"},
        {"id": 395, "signature": "public int longestSubstring(String s, int k)"},
    ]),
    ("字符串", [
        {"id": 14, "signature": "public String longestCommonPrefix(String[] strs)"},
        {"id": 415, "signature": "public String addStrings(String num1, String num2)"},
        {"id": 43, "signature": "public String multiply(String num1, String num2)"},
        {"id": 151, "signature": "public String reverseWords(String s)"},
        {"id": 165, "signature": "public int compareVersion(String version1, String version2)"},
        {"id": 8, "signature": "public int myAtoi(String s)"},
        {"id": 5, "signature": "public String longestPalindrome(String s)"},
        {"id": 468, "signature": "public String validIPAddress(String queryIP)"},
        {"id": 316, "signature": "public String removeDuplicateLetters(String s)"},
    ]),
    ("栈与队列", [
        {"id": 20, "signature": "public boolean isValid(String s)"},
        {"id": 71, "signature": "public String simplifyPath(String path)"},
        {"id": 394, "signature": "public String decodeString(String s)"},
        {"id": 227, "signature": "public int calculate(String s)"},
        {"id": 224, "signature": "public int calculate(String s)"},
        {"id": 739, "signature": "public int[] dailyTemperatures(int[] temperatures)"},
        {"id": 402, "signature": "public String removeKdigits(String num, int k)"},
        {"id": 84, "signature": "public int largestRectangleArea(int[] heights)"},
        {"id": 85, "signature": "public int maximalRectangle(char[][] matrix)"},
        {"id": 678, "signature": "public boolean checkValidString(String s)"},
        {"id": 32, "signature": "public int longestValidParentheses(String s)"},
    ]),
    ("二分查找", [
        {"id": 792, "signature": "public int search(int[] nums, int target)"},
        {"id": 69, "signature": "public int mySqrt(int x)"},
        {"id": 34, "signature": "public int[] searchRange(int[] nums, int target)"},
        {"id": 74, "signature": "public boolean searchMatrix(int[][] matrix, int target)"},
        {"id": 153, "signature": "public int findMin(int[] nums)"},
        {"id": 33, "signature": "public int search(int[] nums, int target)"},
        {"id": 162, "signature": "public int findPeakElement(int[] nums)"},
        {"id": 287, "signature": "public int findDuplicate(int[] nums)"},
        {"id": 4, "signature": "public double findMedianSortedArrays(int[] nums1, int[] nums2)"},
    ]),
    ("矩阵", [
        {"id": 54, "signature": "public List<Integer> spiralOrder(int[][] matrix)"},
        {"id": 100293, "signature": "public int[] spiralArray(int[][] array)"},
        {"id": 59, "signature": "public int[][] generateMatrix(int n)"},
        {"id": 48, "signature": "public void rotate(int[][] matrix)"},
        {"id": 498, "signature": "public int[] findDiagonalOrder(int[][] mat)"},
        {"id": 100276, "signature": "public boolean findNumberIn2DArray(int[][] matrix, int target)"},
        {"id": 240, "signature": "public boolean searchMatrix(int[][] matrix, int target)"},
        {"id": 329, "signature": "public int longestIncreasingPath(int[][] matrix)"},
    ]),
    ("二叉树", [
        {"id": 104, "signature": "public int maxDepth(TreeNode root)"},
        {"id": 94, "signature": "public List<Integer> inorderTraversal(TreeNode root)"},
        {"id": 144, "signature": "public List<Integer> preorderTraversal(TreeNode root)"},
        {"id": 145, "signature": "public List<Integer> postorderTraversal(TreeNode root)"},
        {"id": 102, "signature": "public List<List<Integer>> levelOrder(TreeNode root)"},
        {"id": 103, "signature": "public List<List<Integer>> zigzagLevelOrder(TreeNode root)"},
        {"id": 101, "signature": "public boolean isSymmetric(TreeNode root)"},
        {"id": 226, "signature": "public TreeNode invertTree(TreeNode root)"},
        {"id": 100288, "signature": "public TreeNode mirrorTree(TreeNode root)"},
        {"id": 105, "signature": "public TreeNode buildTree(int[] preorder, int[] inorder)"},
        {"id": 106, "signature": "public TreeNode buildTree(int[] inorder, int[] postorder)"},
        {"id": 297, "type": "design", "members": ["public String serialize(TreeNode root)", "public TreeNode deserialize(String data)"]},
        {"id": 112, "signature": "public boolean hasPathSum(TreeNode root, int targetSum)"},
        {"id": 129, "signature": "public int sumNumbers(TreeNode root)"},
        {"id": 113, "signature": "public List<List<Integer>> pathSum(TreeNode root, int targetSum)"},
        {"id": 110, "signature": "public boolean isBalanced(TreeNode root)"},
        {"id": 543, "signature": "public int diameterOfBinaryTree(TreeNode root)"},
        {"id": 199, "signature": "public List<Integer> rightSideView(TreeNode root)"},
        {"id": 662, "signature": "public int widthOfBinaryTree(TreeNode root)"},
        {"id": 998, "signature": "public boolean isCompleteTree(TreeNode root)"},
        {"id": 98, "signature": "public boolean isValidBST(TreeNode root)"},
        {"id": 230, "signature": "public int kthSmallest(TreeNode root, int k)"},
        {"id": 100333, "signature": "public int findTargetNode(TreeNode root, int cnt)"},
        {"id": 450, "signature": "public TreeNode deleteNode(TreeNode root, int key)"},
        {"id": 100305, "signature": "public Node treeToDoublyList(Node root)"},
        {"id": 236, "signature": "public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q)"},
        {"id": 572, "signature": "public boolean isSubtree(TreeNode root, TreeNode subRoot)"},
        {"id": 100287, "signature": "public boolean isSubStructure(TreeNode A, TreeNode B)"},
        {"id": 114, "signature": "public void flatten(TreeNode root)"},
        {"id": 124, "signature": "public int maxPathSum(TreeNode root)"},
        {"id": 96, "signature": "public int numTrees(int n)"},
    ]),
])
CHAPTERS.update(OrderedDict([
    ("图论", [
        {"id": 200, "signature": "public int numIslands(char[][] grid)"},
        {"id": 695, "signature": "public int maxAreaOfIsland(int[][] grid)"},
        {"id": 207, "signature": "public boolean canFinish(int numCourses, int[][] prerequisites)"},
        {"id": 99990023, "signature": "public boolean detectCycle(int numCourses, int[][] dependencies)"},
        {"id": 210, "signature": "public int[] findOrder(int numCourses, int[][] prerequisites)"},
    ]),
    ("回溯", [
        {"id": 78, "signature": "public List<List<Integer>> subsets(int[] nums)"},
        {"id": 46, "signature": "public List<List<Integer>> permute(int[] nums)"},
        {"id": 47, "signature": "public List<List<Integer>> permuteUnique(int[] nums)"},
        {"id": 39, "signature": "public List<List<Integer>> combinationSum(int[] candidates, int target)"},
        {"id": 40, "signature": "public List<List<Integer>> combinationSum2(int[] candidates, int target)"},
        {"id": 22, "signature": "public List<String> generateParenthesis(int n)"},
        {"id": 93, "signature": "public List<String> restoreIpAddresses(String s)"},
        {"id": 79, "signature": "public boolean exist(char[][] board, String word)"},
        {"id": 51, "signature": "public List<List<String>> solveNQueens(int n)"},
        {"id": 679, "signature": "public boolean judgePoint24(int[] cards)"},
    ]),
    ("股票问题", [
        {"id": 121, "signature": "public int maxProfit(int[] prices)"},
        {"id": 122, "signature": "public int maxProfit(int[] prices)"},
        {"id": 123, "signature": "public int maxProfit(int[] prices)"},
    ]),
    ("贪心", [
        {"id": 55, "signature": "public boolean canJump(int[] nums)"},
        {"id": 45, "signature": "public int jump(int[] nums)"},
        {"id": 134, "signature": "public int canCompleteCircuit(int[] gas, int[] cost)"},
        {"id": 670, "signature": "public int maximumSwap(int num)"},
        {"id": 135, "signature": "public int candy(int[] ratings)"},
        {"id": 179, "signature": "public String largestNumber(int[] nums)"},
    ]),
    ("动态规划", [
        {"id": 100274, "signature": "public int fib(int n)"},
        {"id": 70, "signature": "public int climbStairs(int n)"},
        {"id": 100277, "signature": "public int numWays(int n)"},
        {"id": 53, "signature": "public int maxSubArray(int[] nums)"},
        {"id": 100304, "signature": "public int maxSubArray(int[] nums)"},
        {"id": 152, "signature": "public int maxProduct(int[] nums)"},
        {"id": 198, "signature": "public int rob(int[] nums)"},
        {"id": 213, "signature": "public int rob(int[] nums)"},
        {"id": 62, "signature": "public int uniquePaths(int m, int n)"},
        {"id": 63, "signature": "public int uniquePathsWithObstacles(int[][] obstacleGrid)"},
        {"id": 64, "signature": "public int minPathSum(int[][] grid)"},
        {"id": 120, "signature": "public int minimumTotal(List<List<Integer>> triangle)"},
        {"id": 221, "signature": "public int maximalSquare(char[][] matrix)"},
        {"id": 279, "signature": "public int numSquares(int n)"},
        {"id": 322, "signature": "public int coinChange(int[] coins, int amount)"},
        {"id": 518, "signature": "public int change(int amount, int[] coins)"},
        {"id": 91, "signature": "public int numDecodings(String s)"},
        {"id": 139, "signature": "public boolean wordBreak(String s, List<String> wordDict)"},
        {"id": 416, "signature": "public boolean canPartition(int[] nums)"},
        {"id": 300, "signature": "public int lengthOfLIS(int[] nums)"},
        {"id": 673, "signature": "public int findNumberOfLIS(int[] nums)"},
        {"id": 718, "signature": "public int findLength(int[] nums1, int[] nums2)"},
        {"id": 516, "signature": "public int longestPalindromeSubseq(String s)"},
        {"id": 1250, "signature": "public int longestCommonSubsequence(String text1, String text2)"},
        {"id": 72, "signature": "public int minDistance(String word1, String word2)"},
        {"id": 97, "signature": "public boolean isInterleave(String s1, String s2, String s3)"},
        {"id": 264, "signature": "public int nthUglyNumber(int n)"},
        {"id": 10, "signature": "public boolean isMatch(String s, String p)"},
        {"id": 44, "signature": "public boolean isMatch(String s, String p)"},
        {"id": 923, "signature": "public int superEggDrop(int k, int n)"},
    ]),
    ("堆", [
        {"id": 215, "signature": "public int findKthLargest(int[] nums, int k)"},
        {"id": 100301, "signature": "public int[] inventoryManagement(int[] stock, int cnt)"},
        {"id": 347, "signature": "public int[] topKFrequent(int[] nums, int k)"},
        {"id": 253, "signature": "public int minMeetingRooms(int[][] intervals)"},
        {"id": 99990006, "signature": "public void heapSort(int[] nums)"},
    ]),
    ("排序与分治", [
        {"id": 56, "signature": "public int[][] merge(int[][] intervals)"},
        {"id": 99990005, "signature": "public void mergeSort(int[] nums)"},
        {"id": 100318, "signature": "public int reversePairs(int[] nums)"},
        {"id": 99990004, "signature": "public void quickSort(int[] nums)"},
    ]),
    ("设计题", [
        {"id": 155, "type": "design", "members": ["public 题155_最小栈()", "public void push(int val)", "public void pop()", "public int top()", "public int getMin()"]},
        {"id": 232, "type": "design", "members": ["public 题232_用栈实现队列()", "public void push(int x)", "public int pop()", "public int peek()", "public boolean empty()"]},
        {"id": 100273, "type": "design", "members": ["public 题100273_用两个栈实现队列()", "public void appendTail(int value)", "public int deleteHead()"]},
        {"id": 225, "type": "design", "members": ["public 题225_用队列实现栈()", "public void push(int x)", "public int pop()", "public int top()", "public boolean empty()"]},
        {"id": 208, "type": "design", "members": ["public 题208_实现Trie前缀树()", "public void insert(String word)", "public boolean search(String word)", "public boolean startsWith(String prefix)"]},
        {"id": 384, "type": "design", "members": ["public 题384_打乱数组(int[] nums)", "public int[] reset()", "public int[] shuffle()"]},
        {"id": 295, "type": "design", "members": ["public 题295_数据流的中位数()", "public void addNum(int num)", "public double findMedian()"]},
        {"id": 146, "type": "design", "members": ["public 题146_LRU缓存机制(int capacity)", "public int get(int key)", "public void put(int key, int value)"]},
        {"id": 460, "type": "design", "members": ["public 题460_LFU缓存(int capacity)", "public int get(int key)", "public void put(int key, int value)"]},
        {"id": 903, "type": "design", "members": ["public int rand10()"]},
    ]),
    ("数学与模拟", [
        {"id": 7, "signature": "public int reverse(int x)"},
        {"id": 9, "signature": "public boolean isPalindrome(int x)"},
        {"id": 136, "signature": "public int singleNumber(int[] nums)"},
        {"id": 50, "signature": "public double myPow(double x, int n)"},
        {"id": 99990009, "signature": "public String addBase36(String num1, String num2)"},
        {"id": 400, "signature": "public int findNthDigit(int n)"},
        {"id": 100343, "signature": "public int lastRemaining(int n, int m)"},
        {"id": 99990002, "signature": "public int backToOrigin(int steps)"},
        {"id": 440, "signature": "public int findKthNumber(int n, int k)"},
    ]),
]))

IMPORTS = {
    "数组与双指针": "import java.util.*;",
    "矩阵": "import java.util.*;",
    "二叉树": "import java.util.*;",
    "回溯": "import java.util.*;",
    "动态规划": "import java.util.*;",
}

CHAPTER_GUIDE = {
    "数组与双指针": {
        "focus": "数组原地操作、相向双指针与排序后夹逼的高频模板。",
        "order": "本章刷题顺序：双指针入门 -> 原地数组操作 -> 相向夹逼 -> 排序后双指针 -> 综合难题。",
    },
    "滑动窗口": {
        "focus": "面试里最常考的不定长窗口与单调队列窗口。",
        "order": "本章刷题顺序：基础窗口模板 -> 计数约束窗口 -> 覆盖型窗口 -> 单调队列窗口 -> 复杂变体。",
    },
    "字符串": {
        "focus": "字符串扫描、切分、进位模拟与边界处理。",
        "order": "本章刷题顺序：基础模拟 -> 进位与比较 -> 输入清洗 -> 边界处理 -> 贪心栈变体。",
    },
    "栈与队列": {
        "focus": "括号、表达式、单调栈和路径回退类题目。",
        "order": "本章刷题顺序：基础栈匹配 -> 路径/解码模拟 -> 计算器 -> 单调栈 -> 复杂括号题。",
    },
    "二分查找": {
        "focus": "标准二分模板、边界二分和答案空间二分。",
        "order": "本章刷题顺序：标准模板 -> 边界查找 -> 二维映射 -> 旋转数组 -> 值域/分割线二分。",
    },
    "矩阵": {
        "focus": "矩阵模拟、坐标推进和二维搜索。",
        "order": "本章刷题顺序：基础遍历 -> 构造与旋转 -> 行列有序搜索 -> 记忆化搜索。",
    },
    "二叉树": {
        "focus": "遍历、构造、路径、BST 与树形 DP 的面试主线。",
        "order": "本章刷题顺序：树高与遍历 -> 层序 -> 基础性质 -> 构造与序列化 -> 路径/树形 DP -> BST -> 综合难题。",
    },
    "图论": {
        "focus": "网格 DFS/BFS 与课程表类拓扑排序。",
        "order": "本章刷题顺序：网格连通块 -> 拓扑判环 -> 输出拓扑序。",
    },
    "回溯": {
        "focus": "子集、排列、组合和棋盘搜索的回溯模板。",
        "order": "本章刷题顺序：子集母题 -> 排列 -> 组合 -> 字符串切分 -> 棋盘/高难搜索。",
    },
    "股票问题": {
        "focus": "股票状态机动态规划的典型递进。",
        "order": "本章刷题顺序：一次交易 -> 无限次交易 -> 限次交易。",
    },
    "贪心": {
        "focus": "局部最优到全局最优的高频数组贪心。",
        "order": "本章刷题顺序：可达性判断 -> 最少步数 -> 起点选择/局部交换 -> 复杂排序贪心。",
    },
    "动态规划": {
        "focus": "从线性 DP 到背包、序列、字符串和困难状态设计。",
        "order": "本章刷题顺序：线性入门 -> 路径型 -> 背包型 -> 序列型 -> 字符串型 -> 困难状态设计。",
    },
    "堆": {
        "focus": "TopK、动态最值与堆结构应用。",
        "order": "本章刷题顺序：单堆 TopK -> 双向筛选 -> 区间调度 -> 手写堆。",
    },
    "排序与分治": {
        "focus": "排序后处理、归并统计和快排分区。",
        "order": "本章刷题顺序：排序后直接应用 -> 归并分治统计 -> 快排分区。",
    },
    "设计题": {
        "focus": "接口设计、复杂度约束和数据结构配合。",
        "order": "本章刷题顺序：基础栈队列设计 -> Trie/随机化 -> 数据流 -> 缓存设计。",
    },
    "数学与模拟": {
        "focus": "数值规律、公式推导与细节模拟。",
        "order": "本章刷题顺序：基础数字处理 -> 位与幂 -> 规律找数 -> 环形递推 -> 字典序难题。",
    },
}

FALLBACK_TAGS = {
    "数组与双指针": "数组、双指针",
    "滑动窗口": "滑动窗口、双指针",
    "字符串": "字符串、模拟",
    "栈与队列": "栈、队列",
    "二分查找": "二分查找、数组",
    "矩阵": "矩阵、模拟",
    "二叉树": "二叉树、DFS",
    "图论": "图论、遍历",
    "回溯": "回溯、搜索",
    "股票问题": "股票、状态转移",
    "贪心": "贪心、数组",
    "动态规划": "动态规划、状态转移",
    "堆": "堆、优先队列",
    "排序与分治": "排序、分治",
    "设计题": "设计、数据结构",
    "数学与模拟": "数学、模拟",
}

FALLBACK_CORE = {
    "数组与双指针": "先把数组整理成更适合移动指针的形态，常见做法是排序、原地换位或维护前后边界。然后利用左右指针、快慢指针或固定一位再夹逼，把暴力枚举压到线性或平方复杂度。",
    "滑动窗口": "这类题先明确窗口里到底维护什么状态，再决定右边何时扩、左边何时缩。面试里关键是解释清楚窗口为什么合法，以及收缩后为什么不会漏掉答案。",
    "字符串": "先判断字符串是按字符流顺序扫描，还是按片段切分比较。把空格、前导零、分隔符这些边界统一后，再用模拟、双指针或栈推进。",
    "栈与队列": "一旦题目里出现括号匹配、最近更大更小、表达式优先级或路径回退，就要想到栈。栈里只保留下一步真正需要的信息，很多回头看的过程都能改成一次遍历。",
    "二分查找": "先确认答案空间有没有单调性，再决定二分的是下标、值域还是某条分割线。写代码前先把左右边界和循环不变量说清楚，后面就不容易写崩。",
    "矩阵": "矩阵题先定方向，再定状态：是按层模拟、按行列搜索，还是从每个格子做 DFS。相比一维数组，更容易错的是坐标更新、越界判断和是否重复访问。",
    "二叉树": "树题先想清楚递归函数要从子树拿什么信息，再决定是前序构造、中序校验，还是后序汇总答案。只要返回值语义说清楚，代码通常不会太乱。",
    "图论": "先把题目抽成点和边，再决定用 DFS、BFS 还是拓扑排序。访问标记设计得是否清楚，往往比代码长短更能体现你是不是真的懂。",
    "回溯": "先定义一层递归代表什么选择，再把路径、可选集合和终止条件讲清楚。真正拉开差距的是剪枝和去重：什么时候可以提前停，什么时候必须继续试。",
    "股票问题": "股票题不要急着背结论，先把每一天能处于哪些状态说清楚。一次交易、多次交易和限制交易次数，核心都在于状态含义和转移来源。",
    "贪心": "贪心题的关键不是“顺手这么做”，而是证明当前局部决策不会破坏后续最优。面试里把这个不可回退的理由讲出来，答案才算真正立住。",
    "动态规划": "动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。",
    "堆": "当题目只关心当前最值、前 k 名或一批动态变化的数据时，堆通常比全量排序更合适。面试里要把堆顶含义、堆规模以及这样做为什么够用说清楚。",
    "排序与分治": "这类题通常依赖排序后的顺序信息，或者依赖分治在 merge 阶段顺手统计答案。比较规则、分区逻辑或合并过程只要讲清楚，整体就会很顺。",
    "设计题": "设计题先把对外接口和复杂度要求说清楚，再反推底层数据结构该怎么选。面试官更关心的是接口之间如何配合，以及每个操作为什么能达标。",
    "数学与模拟": "这类题先别急着上代码，先用几个小样例找规律，把公式、进位、循环节或递推关系整理出来。规律想清楚后，代码往往只是按规则细致地模拟。",
}

FALLBACK_FOCUS = {
    "数组与双指针": "排序是否必要、去重顺序、原地修改时的越界和重复交换。",
    "滑动窗口": "窗口状态定义是否完整、左右边界更新顺序、复杂度是否真正做到线性。",
    "字符串": "空串、前导零、连续分隔符以及字符分类规则是否处理严谨。",
    "栈与队列": "入栈出栈时机、栈中元素含义、遍历结束后的补充结算。",
    "二分查找": "边界收缩是否正确、mid 写法是否防溢出、不变量能否一直成立。",
    "矩阵": "行列边界、访问标记、方向数组和起点选择。",
    "二叉树": "递归返回值语义、空节点基准、前中后序遍历顺序是否选对。",
    "图论": "访问状态设计、是否会重复访问、连通块或环的判定依据。",
    "回溯": "递归树的层和枝怎么定义、哪些分支能提前剪掉、去重条件写在何处。",
    "股票问题": "状态定义是否区分清楚、初始化和转移顺序、是否能做空间压缩。",
    "贪心": "局部最优为何能推出全局最优、反例是否存在、边界段如何处理。",
    "动态规划": "状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。",
    "堆": "堆顶代表什么、入堆和出堆的时机、复杂度为何优于排序。",
    "排序与分治": "分区或 merge 过程是否稳定、统计逻辑是否会漏算或重算。",
    "设计题": "接口复杂度、核心数据结构职责划分、异常边界是否有默认返回。",
    "数学与模拟": "公式推导是否严密、溢出风险、边界样例能否手算通过。",
}

FALLBACK_TIP = {
    "数组与双指针": "先想排序或定位，再想指针怎么缩空间。",
    "滑动窗口": "先扩到合法，再缩到极致。",
    "字符串": "字符串题先把输入格式统一处理。",
    "栈与队列": "先想谁最后进来、谁最先被结算。",
    "二分查找": "先定不变量，再写循环。",
    "矩阵": "先画坐标和方向，再写代码。",
    "二叉树": "先定义递归函数到底返回什么。",
    "图论": "先建模，再选遍历。",
    "回溯": "路径、选择、结束条件三件事先说清。",
    "股票问题": "先列状态，再写转移。",
    "贪心": "能不能不回头，是贪心成立的核心。",
    "动态规划": "先定义状态，再谈优化。",
    "堆": "只维护需要的那部分最值。",
    "排序与分治": "分治题最值钱的是 merge 过程。",
    "设计题": "接口先立住，复杂度再落地。",
    "数学与模拟": "先用小样例手推一遍。",
}

def sanitize_identifier(text: str) -> str:
    text = re.sub(r"[^0-9A-Za-z_\u4e00-\u9fff]", "", text)
    if not text:
        return "题目"
    if text[0].isdigit():
        text = "题" + text
    return text


def problem_class_name(problem):
    return sanitize_identifier(f"题{problem['id']}_{problem['title']}")


def signature_key(signature: str):
    m = re.match(r"public\s+([\w<>\[\]]+)\s+(\w+)\((.*)\)", signature.strip())
    if not m:
        return None
    params = []
    if m.group(3).strip():
        for part in m.group(3).split(','):
            params.append(part.strip().rsplit(' ', 1)[0])
    return m.group(2) + "(" + ",".join(params) + ")"


def default_return(signature: str, owner=None):
    sig = signature.strip()
    if owner and re.match(rf"public\s+{re.escape(owner)}\(", sig):
        return None
    m = re.match(r"public\s+([\w<>\[\]]+)\s+(\w+)\((.*)\)", sig)
    if not m:
        return None
    rtype = m.group(1)
    if rtype == "void":
        return None
    if rtype == "boolean":
        return "return false;"
    if rtype == "int":
        return "return 0;"
    if rtype == "double":
        return "return 0D;"
    if rtype == "long":
        return "return 0L;"
    if rtype == "int[]":
        return "return new int[0];"
    if rtype == "int[][]":
        return "return new int[0][0];"
    if rtype == "char[]":
        return "return new char[0];"
    return "return null;"


def method_lines(signature: str, indent: int = 1, owner=None):
    space = "    " * indent
    body = default_return(signature, owner)
    lines = [space + signature + " {"]
    if body:
        lines.append(space + "    " + body)
    lines.append(space + "}")
    return lines


def chapter_comment(name):
    guide = CHAPTER_GUIDE[name]
    return [
        "/**",
        f" * 刷题定位：{guide['focus']}",
        f" * {guide['order']}",
        " */",
    ]


def infer_tags(problem, chapter):
    title = problem["title"]
    if title == "最长回文子串":
        return "字符串、中心扩展"
    if title == "字符串相加" or title == "字符串相乘":
        return "字符串、模拟、进位处理"
    if title == "翻转字符串里的单词":
        return "字符串、双指针、模拟"
    if title == "比较版本号":
        return "字符串、分割、模拟"
    if "atoi" in title:
        return "字符串、模拟、边界处理"
    if title == "验证IP地址":
        return "字符串、模拟、分类讨论"
    if "三数" in title:
        return "数组、排序、双指针"
    if title == "合并两个有序数组":
        return "数组、双指针、原地修改"
    if title == "下一个排列":
        return "数组、贪心、排列"
    if title == "删除排序数组中的重复项":
        return "数组、快慢指针、原地修改"
    if title == "颜色分类":
        return "数组、双指针、原地交换"
    if title == "移动零":
        return "数组、快慢指针、原地操作"
    if title == "轮转数组":
        return "数组、翻转、原地修改"
    if "层序" in title:
        return "二叉树、层序遍历、BFS"
    if "右视图" in title or "最大宽度" in title:
        return "二叉树、层序遍历、BFS"
    if "前序" in title or "中序" in title or "后序" in title:
        return "二叉树、遍历、DFS"
    if "最近公共祖先" in title:
        return "二叉树、递归、分治"
    if "最大路径和" in title or "直径" in title:
        return "二叉树、树形动态规划"
    if "完全性检验" in title:
        return "二叉树、层序遍历、BFS"
    if "双向链表" in title:
        return "二叉搜索树、中序遍历、链表化"
    if "子结构" in title or "子树" in title:
        return "二叉树、递归、匹配"
    if "展开为链表" in title:
        return "二叉树、前序遍历、链表化"
    if "路径总和" in title:
        return "二叉树、DFS、回溯"
    if "股票" in title:
        return "股票、状态转移"
    if "回文" in title:
        return "字符串、双指针"
    if "矩阵" in title or "二维数组" in title:
        return "矩阵、模拟"
    if "岛屿" in title:
        return "图论、DFS、矩阵"
    if "课程表" in title or "循环依赖" in title:
        return "图论、拓扑排序"
    if "排列" in title:
        return "回溯、排列"
    if "组合总和" in title or title == "子集" or "N皇后" in title or "24 点" in title:
        return "回溯、搜索"
    if "缓存" in title or "栈实现队列" in title or "队列实现栈" in title or "Trie" in title or "中位数" in title or "打乱数组" in title:
        return "设计、数据结构"
    if "平方根" in title or "二分查找" in title or "旋转排序数组" in title or "峰值" in title:
        return "二分查找、数组"
    if "括号" in title or "计算器" in title or "路径" in title or "温度" in title:
        return "栈、模拟"
    if "动态规划" in chapter or chapter == "动态规划":
        return "动态规划、状态转移"
    return FALLBACK_TAGS[chapter]


def infer_core(problem, chapter):
    title = problem["title"]
    if title == "最长回文子串":
        return "面试里最自然的切入点是枚举回文中心，再向两边扩展。这样既容易解释奇偶长度两种情况，也能把状态转移讲得比纯 DP 更直观。"
    if title == "字符串相加":
        return "这题本质就是把十进制竖式加法搬到字符串上做。双指针从末尾往前扫，每次处理当前位和进位，不需要真的转成大整数。"
    if title == "翻转字符串里的单词":
        return "重点不是单纯 reverse，而是先统一多余空格，再按单词重组顺序。面试里常见写法是从后往前找单词，或者整体翻转后再局部翻转。"
    if title == "比较版本号":
        return "版本号题先把每一段当成独立数字看待，而不是直接按字符串字典序比较。逐段解析、补零对齐后比较，就能自然处理前导零和段数不同。"
    if "atoi" in title:
        return "这题真正考的是边界处理：前导空格、正负号、非数字截断和 32 位溢出。先按字符流线性扫描，再在累积阶段做越界保护会更稳。"
    if title == "验证IP地址":
        return "先判断是 IPv4 还是 IPv6 的候选格式，再分别校验每一段是否合法。面试里关键不是 split 本身，而是前导零、段数和十六进制字符范围。"
    if title == "合并两个有序数组":
        return "如果从前往后合并，就会覆盖 nums1 里还没用到的值。更稳的写法是从尾部开始回填，把最大的数先放到最终位置。"
    if title == "删除排序数组中的重复项":
        return "排序数组去重最适合用快慢指针。慢指针维护去重后数组的结尾，快指针负责扫描新值，一旦遇到不同元素就写到慢指针下一个位置。"
    if title == "颜色分类":
        return "这题最适合讲荷兰国旗问题。用三个区域分别维护 0、1、2 的边界，单次扫描里通过交换把当前元素放回正确区域。"
    if title == "移动零":
        return "移动零的重点是既保持非零元素相对顺序，又尽量原地完成。快指针找非零数，慢指针负责把它们压到前面，最后补零即可。"
    if title == "轮转数组":
        return "轮转数组最常见的面试解法是三次翻转。先整体翻转，再分别翻转前 k 段和后半段，就能在 O(1) 额外空间内完成。"
    if "层序遍历" in title and "锯齿" not in title:
        return "层序遍历最稳的切法就是 BFS。队列里按层推进，每轮先固定当前层节点数，再把这一层的值收集出来，结构和答案天然对应。"
    if "锯齿" in title:
        return "锯齿层序遍历仍然是标准 BFS，只是每一层的写入方向会交替变化。面试里可以用双端队列或层列表加反转来表达这种方向切换。"
    if "右视图" in title:
        return "右视图的本质是每一层最后被看到的那个节点。无论用 BFS 取每层最后一个，还是 DFS 优先走右子树，核心都是按层保留最右侧信息。"
    if title == "二叉树的最近公共祖先":
        return "最近公共祖先这题适合用信息从子树向上汇总的递归思路。若左右子树各自找到一个目标，当前节点就是答案；否则把非空结果继续往上返回。"
    if title == "二叉树的中序遍历" or title == "二叉树的前序遍历" or title == "二叉树的后序遍历":
        return "遍历题面试里一般要能同时说出递归写法和迭代写法。关键不是背模板，而是先明确访问根节点的时机，再决定栈里要暂存哪些节点。"
    if title == "对称二叉树":
        return "对称二叉树不是比较同一棵子树内部，而是比较两棵镜像子树。递归时一边看左孩子，另一边就必须看右孩子，顺序不能写反。"
    if title == "二叉树的最大深度":
        return "这题是最基础的树高问题。递归写法直接取左右子树最大深度再加一，面试里顺手补一个 BFS 按层计数的思路会更完整。"
    if title == "平衡二叉树":
        return "平衡二叉树更适合后序遍历，因为当前节点是否平衡依赖左右子树高度。面试里常见优化是让不平衡状态尽早返回，避免重复算高度。"
    if title == "验证二叉搜索树":
        return "验证 BST 的常见错误是只比较父子节点，而不是整棵子树的取值范围。更稳的写法是中序遍历看是否严格递增，或递归传上下界。"
    if title == "二叉树的直径":
        return "直径题和最大路径很像，都是后序汇总左右子树信息。区别在于这里更新答案时用左右高度之和，而返回给父节点的仍然只能是一边高度加一。"
    if title == "路径总和 II":
        return "路径总和 II 既要判可达，又要把整条路径收集出来，因此递归时必须维护路径数组并在回溯时撤销选择。只有走到叶子且和匹配时才能加入答案。"
    if title == "路径总和":
        return "路径总和 I 只需要判断是否存在合法根到叶路径。递归时不断减去当前节点值，走到叶子时检查剩余目标是否刚好为零即可。"
    if title == "翻转二叉树" or title == "二叉树的镜像":
        return "这题本质就是对每个节点交换左右孩子。面试里最自然的表达是前序递归或层序遍历，每访问到一个节点就完成一次交换。"
    if title == "二叉树的完全性检验":
        return "完全二叉树检验常用 BFS。只要层序遍历过程中已经见过空节点，后面再出现非空节点，就说明结构断层，不可能是完全二叉树。"
    if title == "二叉搜索树与双向链表":
        return "BST 转双向链表的本质是把中序遍历序列原地串起来。面试里要明确维护前驱节点和头节点，遍历到当前节点时完成双向连接。"
    if title == "树的子结构" or title == "另一个树的子树":
        return "这类匹配题通常拆成两层递归：先在大树里枚举可能的起点，再从当前起点出发判断两棵树是否匹配。空树和空节点的判定规则要提前说清。"
    if title == "二叉树展开为链表":
        return "展开为链表的关键是保持先序遍历顺序，同时把左子树整体搬到右边。面试里常见写法是递归返回尾节点，或者用反向先序把链表从后往前串。"
    if title == "二叉搜索树的第k大节点" or title == "二叉搜索树中第K小的元素":
        return "BST 的有序性决定了中序遍历天然是升序，反向中序则天然是降序。面试里只要把遍历顺序和计数停下来的时机讲清楚，题就很直接。"
    if title == "二叉树最大宽度":
        return "最大宽度别只数节点个数，而要给每个节点一个完全二叉树里的虚拟编号。这样同层最左和最右编号之差加一，才是真正的宽度。"
    if problem["id"] == 4:
        return "这题不是把两个数组真的合并，而是去找一条合法分割线。保证左半边元素个数固定，再用二分只在较短数组上移动切口，就能把难题降成边界判断题。"
    if problem["id"] == 41:
        return "这题的关键不是排序，而是把值放回它应该在的位置。只要数字落在 [1, n] 范围内，就尝试把它交换到下标 value - 1 上，最后第一个位置不对的地方就是答案。"
    if problem["id"] == 42:
        return "接雨水本质是在每个位置找左右挡板。双指针写法的解释重点是：较短一侧的上界已经确定，所以当前这一格的水量可以立刻结算。"
    if problem["id"] == 76:
        return "最小覆盖子串不是暴力枚举所有区间，而是维护一个始终可解释的窗口。先扩张直到满足覆盖要求，再尽量收缩左边界，过程中持续更新最优答案。"
    if problem["id"] == 84:
        return "柱状图最大矩形最自然的切入点是：每根柱子都想知道自己能向左右延伸多远。单调栈正好能在一次遍历里找到左右第一个更矮的位置。"
    if problem["id"] == 105:
        return "前序遍历的第一个数一定是当前子树的根，中序遍历负责把左右子树边界切出来。面试里最关键的是说清楚如何根据中序位置切分左右区间。"
    if problem["id"] == 106:
        return "后序遍历的最后一个数就是根节点，这和 105 的思路完全对称。找到根在中序中的位置后，左右子树长度就固定了，剩下只是按区间递归构造。"
    if problem["id"] == 124:
        return "最大路径和最容易误判的点是：递归返回给父节点的只能是一条单臂路径，但更新全局答案时可以把左右两边都接上。返回值和全局最优值的含义并不相同。"
    if problem["id"] == 134:
        return "加油站题先看总油量是否足够覆盖总消耗，不够就直接无解。若总量可行，当某一段累计油量变负时，说明这段中的任何点都不可能是起点。"
    if problem["id"] == 179:
        return "最大数的关键不在普通升降序，而在自定义比较规则：比较 a+b 和 b+a 哪个更大。只要能把这个比较器的含义解释清楚，后面的排序就只是实现细节。"
    if problem["id"] == 198 or problem["id"] == 213:
        return "打家劫舍类题的核心都是把选择拆成“偷当前”与“不偷当前”两种来源。先把状态含义说清楚，再决定是线性转移还是把环拆成两条线性子问题。"
    if problem["id"] == 224 or problem["id"] == 227:
        return "计算器题先把数字读取、多位数处理和符号结算这三件事拆开。没有括号时重点在优先级，有括号时重点在进入和退出括号时如何保存现场。"
    if problem["id"] == 239:
        return "滑动窗口最大值不需要每次重扫窗口，而是维护一个单调递减队列。队首始终是当前窗口最大值候选，窗口右移时把过期元素及时踢掉即可。"
    if problem["id"] == 287:
        return "这题虽然也能做值域二分，但面试里更亮眼的是把数组看成链表并套用快慢指针。因为值域落在索引范围内，重复值就等价于一条环的入口。"
    if problem["id"] == 295:
        return "数据流中位数最经典的做法是两个堆：左边大根堆存较小一半，右边小根堆存较大一半。关键是一直维护好两边的有序关系和数量平衡。"
    if problem["id"] == 297:
        return "序列化与反序列化的重点是设计一种能无损还原树结构的编码。无论用前序还是层序，只要把空节点也记录进去，反序列化时结构信息才不会丢失。"
    if problem["id"] == 300:
        return "LIS 面试通常先说 O(n^2) 的经典 DP，再补上 O(n log n) 的二分优化。优化版并不是在真的构造序列，而是在维护不同长度递增子序列的最小结尾。"
    if problem["id"] == 316:
        return "去除重复字母的关键是既要字典序最小，又不能丢掉后面最后一次出现的字符。单调栈里只要栈顶字符更大、后面还会出现，就可以放心弹掉重来。"
    if problem["id"] == 322 or problem["id"] == 518:
        return "零钱兑换题先把状态定义清楚：一个是最少硬币数，一个是组合总数。面试里最常问的其实是遍历顺序为什么不同，以及这两题为什么不能套同一个模板。"
    if problem["id"] == 329:
        return "矩阵中的最长递增路径如果每个点都暴力 DFS，会重复计算大量后缀路径。记忆化搜索的价值在于：每个格子的最优答案只算一次，之后直接复用。"
    if problem["id"] == 395:
        return "这题常见切法是滑窗或分治，关键是找到让当前区间失效的“坏字符”。只要某个字符出现次数小于 k，它就不可能出现在任何合法答案的中间。"
    if problem["id"] == 402:
        return "移掉 K 位数字的最优策略是尽量让高位更小，所以一旦当前数字比栈顶更小且还允许删除，就要把栈顶弹掉。这个维护尽量递增前缀的思路是面试重点。"
    if problem["id"] == 440:
        return "字典序的第 K 小数字本质是在一棵十叉前缀树上数节点。每次先算某个前缀整棵子树里一共有多少合法数字，再决定是整棵跳过还是向下一层深入。"
    if problem["id"] == 460:
        return "LFU 和 LRU 的不同在于淘汰依据从“最近最少使用”变成了“使用频次最少，同频再比时序”。面试里要先把两个维度如何组织说清楚。"
    if problem["id"] == 923:
        return "鸡蛋掉落直接按楼层和鸡蛋数做 DP 很难优化。更适合面试的解释是反过来定义：给定操作次数和鸡蛋数，最多能确认多少层，这样转移就会非常顺。"
    if problem["id"] in {99990004, 99990005, 99990006}:
        return "手撕排序题的关键不是背代码，而是能把核心过程讲出来。你要能解释为什么分区或调整堆是正确的，以及每一步如何缩小问题规模。"
    return f"{title} 这题可以从“{chapter}”里的常见套路切入。{FALLBACK_CORE[chapter]}"


def infer_focus(problem, chapter):
    title = problem["title"]
    if title == "三数之和":
        return "排序后的去重位置、固定一位后双指针为什么不会漏解，以及结果集中如何避免重复三元组。"
    if title == "盛最多水的容器":
        return "为什么移动短板才有意义、面积公式里的宽度变化、是否能在 O(n) 内完成。"
    if title == "最接近的三数之和":
        return "当前和与 target 的距离更新时机、相同元素是否需要跳过、双指针如何朝更优方向收缩。"
    if title == "下一个排列":
        return "下降点和交换目标的定位、后缀为什么要翻转成升序、全降序数组如何处理。"
    if title == "合并两个有序数组":
        return "为什么必须从尾部回填、m 或 n 为 0 的边界、原地写回时是否会覆盖有效数据。"
    if title == "接雨水":
        return "左右最大值的维护方式、双指针结算依据、是否能从 O(n) 空间优化到 O(1)。"
    if title == "缺失的第一个正数":
        return "原地换位时如何避免死循环、哪些数必须忽略、重复值和越界值如何处理。"
    if title == "删除排序数组中的重复项":
        return "快慢指针各自语义、去重后长度的返回值、原数组前缀是否仍然有序。"
    if title == "颜色分类":
        return "三个区间边界各表示什么、交换后当前下标是否需要重看、单次扫描是否严格成立。"
    if title == "移动零":
        return "非零元素相对顺序能否保持、是否真正原地、补零阶段是否会重复覆盖。"
    if title == "轮转数组":
        return "k 大于数组长度时如何归约、三次翻转各自作用、是否还有环状替换等写法。"
    if title == "验证回文串":
        return "字母数字过滤规则、大小写统一、双指针在遇到无效字符时怎么跳过。"
    if title == "无重复字符的最长子串":
        return "窗口里字符计数还是最近位置、左边界何时跳、重复字符出现后怎么保证窗口仍合法。"
    if title == "最小覆盖子串":
        return "窗口满足条件的判定标准、左边界收缩顺序、最优答案何时更新才不会漏。"
    if title == "滑动窗口最大值":
        return "队列里存值还是存下标、过期元素删除时机、重复值如何共存。"
    if title == "最大连续1的个数 III":
        return "允许翻转的 0 数量如何维护、窗口何时必须收缩、k 为 0 的退化场景。"
    if title == "最长回文子串":
        return "奇偶中心要不要分开写、边界越界如何收口、中心扩展和 DP 的取舍。"
    if title == "字符串相加":
        return "双指针从哪一端开始、进位何时追加、不同长度字符串如何补位。"
    if title == "翻转字符串里的单词":
        return "连续空格压缩、前后空格处理、是否需要额外数组或 StringBuilder。"
    if title == "比较版本号":
        return "前导零是否影响比较、段数不同如何补零、超长数字段是否必须转整数。"
    if title == "字符串相乘":
        return "每一位乘积落在哪两个下标、进位传播顺序、前导零结果如何清理。"
    if "atoi" in title:
        return "空格、符号、非数字截断、溢出保护这四块边界是否都覆盖到了。"
    if title == "验证IP地址":
        return "IPv4 与 IPv6 的分流规则、前导零是否合法、十六进制字符判定是否完整。"
    if title == "去除重复字母":
        return "弹栈条件是否同时满足“更大且后面还会出现”、visited 标记是否同步维护。"
    if title == "有效的括号":
        return "栈空时的异常分支、括号映射关系、遍历结束后栈是否必须清空。"
    if title == "最长有效括号":
        return "栈里该存什么、哨兵位为什么必要、连续合法段如何衔接。"
    if title == "基本计算器" or title == "基本计算器 II":
        return "多位数读取、正负号处理、乘除优先级或括号现场保存这几个环节是否拆清楚。"
    if title == "每日温度":
        return "单调栈维护的是哪种趋势、出栈时如何结算答案、没有更高温度时的默认值。"
    if title == "移掉K位数字":
        return "删除次数耗尽后的尾部处理、前导零清理、单调栈弹出条件是否正确。"
    if title == "有效的括号字符串":
        return "星号三种角色如何统一管理、贪心上下界何时失效、全程是否可能出现负下界。"
    if title == "简化路径":
        return "`.` 和 `..` 的处理优先级、连续斜杠压缩、根目录继续回退时怎么处理。"
    if title == "柱状图中最大的矩形":
        return "栈里存下标的原因、每次出栈的宽度计算、遍历结束后的清栈补算。"
    if title == "最大矩形":
        return "如何把每一行压成柱状图、高度数组更新顺序、与 84 题的连接是否说清。"
    if title == "字符串解码":
        return "数字倍数与括号内容如何配对、嵌套层级怎么回退、多位数字如何连续读取。"
    if title == "搜索旋转排序数组" or title == "寻找旋转排序数组中的最小值":
        return "哪一半有序的判定条件、等号边界怎么收、旋转点靠近边界时是否仍成立。"
    if title == "寻找两个正序数组的中位数":
        return "二分为什么只在短数组上做、分割线左右元素比较、奇偶总长度的答案回填。"
    if title == "x 的平方根":
        return "mid 平方溢出问题、左闭右闭还是左闭右开、返回的是 floor 还是精确根。"
    if title == "二分查找":
        return "模板边界、找不到时的返回值、循环退出条件和 mid 偏移写法。"
    if title == "在排序数组中查找元素的第一个和最后一个位置":
        return "左右边界是否分两次二分、目标不存在时的兜底、区间收缩有没有越界。"
    if title == "搜索二维矩阵" or title == "搜索二维矩阵 II" or title == "二维数组中的查找":
        return "起点为何这样选、行列单调性如何利用、越界退出条件是否明确。"
    if title == "寻找峰值":
        return "峰值存在性的单调性依据、mid 与右侧比较后为什么能舍弃一半区间。"
    if title == "寻找重复数":
        return "快慢指针映射成环的理由，或值域二分时计数单调性为什么成立。"
    if "矩阵" in title or title == "对角线遍历" or title == "顺时针打印矩阵":
        return f"{title} 常被追问边界推进顺序、方向切换条件，以及是否会重复访问同一个格子。"
    if "二叉树" in title or title.startswith("树的") or "二叉搜索树" in title or "路径总和" in title:
        return f"{title} 面试里重点通常是递归函数的定义、空节点基准、以及当前节点如何汇总子树信息。"
    if "岛屿" in title or "课程表" in title or "循环依赖" in title:
        return f"{title} 常追问访问标记怎么设计、为什么不会重复遍历，以及有环或无环是如何被判出来的。"
    if title in {"全排列", "全排列 II", "复原IP地址", "括号生成", "子集", "组合总和", "组合总和 II", "单词搜索", "N皇后", "24 点游戏"}:
        return f"{title} 的面试重点在于递归树怎么定义、哪些分支可以剪掉、以及去重或回溯撤销写在什么位置。"
    if "股票" in title:
        return f"{title} 常被追问状态定义、初始化、是否能滚动优化，以及为什么这样的转移刚好覆盖所有交易情况。"
    if chapter == "动态规划":
        return f"{title} 这题面试里最容易被追问的是状态定义、初始化、遍历顺序，以及压缩空间后语义是否仍然成立。"
    if chapter == "堆":
        return f"{title} 常追问堆顶代表什么、为什么只维护部分元素就够了，以及入堆出堆顺序如何保证复杂度。"
    if chapter == "设计题":
        return f"{title} 这题面试官通常先问接口复杂度，再追问底层结构如何配合，以及异常边界时默认返回什么。"
    return f"{title} 这题面试里常追问{FALLBACK_FOCUS[chapter].rstrip('。')}，以及为什么当前写法能稳定达到题目要求的复杂度。"


def infer_tip(problem, chapter):
    title = problem["title"]
    if title == "三数之和":
        return "记住“排序 + 固定一位 + 左右夹逼 + 连续去重”。"
    if title == "盛最多水的容器":
        return "容器题只移动短板。"
    if title == "最接近的三数之和":
        return "先排序，再盯住“当前差值是否更近”。"
    if title == "下一个排列":
        return "先找下降点，再换刚好更大的，再翻转后缀。"
    if title == "合并两个有序数组":
        return "倒着填，永远不会覆盖未处理值。"
    if title == "接雨水":
        return "谁矮先结算谁。"
    if title == "缺失的第一个正数":
        return "值在 1 到 n 内，就尝试回到自己的坑位。"
    if title == "删除排序数组中的重复项":
        return "慢指针写答案，快指针找新值。"
    if title == "颜色分类":
        return "荷兰国旗三分区。"
    if title == "移动零":
        return "把非零稳定压前面，后面统一补零。"
    if title == "轮转数组":
        return "整体翻、前半翻、后半翻。"
    if title == "验证回文串":
        return "先过滤无关字符，再首尾对撞。"
    if title == "无重复字符的最长子串":
        return "窗口里一旦重复，就移动左边界直到恢复唯一。"
    if title == "最小覆盖子串":
        return "先扩到满足，再缩到最短。"
    if title == "滑动窗口最大值":
        return "队首永远是当前窗口答案。"
    if title == "最大连续1的个数 III":
        return "把 0 的数量当预算。"
    if title == "最长回文子串":
        return "回文子串优先想中心扩展。"
    if title == "字符串相加":
        return "字符串竖式加法。"
    if title == "翻转字符串里的单词":
        return "先清空格，再调单词顺序。"
    if title == "比较版本号":
        return "按段比较，不按字符串整体比较。"
    if title == "字符串相乘":
        return "乘积落点先算位置，再统一处理进位。"
    if "atoi" in title:
        return "先过空格和符号，再一路做溢出保护。"
    if title == "验证IP地址":
        return "先分 IPv4 / IPv6，再逐段校验。"
    if title == "去除重复字母":
        return "能弹就弹，但前提是后面还能遇到它。"
    if title == "有效的括号":
        return "括号题先想栈。"
    if title == "最长有效括号":
        return "无效位置常常要当哨兵。"
    if title == "基本计算器" or title == "基本计算器 II":
        return "先把数字读取和符号结算拆开。"
    if title == "每日温度":
        return "单调栈存的是“还没被解答的下标”。"
    if title == "移掉K位数字":
        return "高位越小越值钱。"
    if title == "有效的括号字符串":
        return "把左括号数量维护成一个区间。"
    if title == "简化路径":
        return "路径题看见 `..` 就想到回退栈。"
    if title == "柱状图中最大的矩形":
        return "每根柱子都在出栈时结算一次最大面积。"
    if title == "最大矩形":
        return "先把二维题压成一排一排柱状图。"
    if title == "字符串解码":
        return "数字和括号配对，出栈时再展开。"
    if title == "寻找两个正序数组的中位数":
        return "中位数题先找分割线，不要先想合并。"
    if title == "寻找重复数":
        return "数组也能判环，因为值会带你跳到下一个索引。"
    if title == "二叉树的最近公共祖先":
        return "左右各找到一个，当前就是答案。"
    if title == "验证二叉搜索树":
        return "BST 校验别只看父子，要看整棵子树范围。"
    if title == "二叉搜索树与双向链表":
        return "中序遍历天然就是双向链表顺序。"
    if title == "二叉树最大宽度":
        return "宽度看编号差，不是看节点数。"
    if title == "树的子结构" or title == "另一个树的子树":
        return "先枚举起点，再做局部匹配。"
    if title == "二叉树展开为链表":
        return "结果顺序必须和先序遍历一致。"
    if title == "二叉树的序列化与反序列化":
        return "想还原结构，就必须把空节点也编码进去。"
    if "股票" in title:
        return "股票题先列状态，再写转移。"
    if chapter == "动态规划":
        return f"{title} 的快记法：先定义状态，再看转移和初始化。"
    if chapter == "堆":
        return f"{title} 的记忆点：堆只维护真正需要的那一小部分信息。"
    if chapter == "设计题":
        return f"{title} 先把接口复杂度说清楚，再反推结构。"
    return f"{title} 的记忆点：{FALLBACK_TIP[chapter]}"


def javadoc(problem, chapter):
    title = problem["title"]
    if problem["url"]:
        link = f' * 力扣链接：<a href="{problem["url"]}">{problem["id"]}. {title}</a>'
    else:
        link = " * 力扣链接：无"
    return [
        "/**",
        f" * {problem['id']}. {title}",
        link,
        f" * 核心思路：{infer_core(problem, chapter)}",
        f" * 面试关注点：{infer_focus(problem, chapter)}",
        f" * Tips：{infer_tip(problem, chapter)}",
        " */",
    ]


def write_chapter(name, items):
    dup = Counter(signature_key(item["signature"]) for item in items if item.get("type") != "design")
    lines = []
    if name in IMPORTS:
        lines.append(IMPORTS[name])
        lines.append("")
    lines.extend(chapter_comment(name))
    lines.append(f"public class {name} {{")
    lines.append("")
    for item in items:
        problem = QMAP[item["id"]]
        if item.get("type") == "design":
            cname = problem_class_name(problem)
            lines.extend(["    " + x for x in javadoc(problem, name)])
            lines.append(f"    public static class {cname} {{")
            for member in item["members"]:
                lines.extend(method_lines(member, 2, cname))
                lines.append("")
            if lines[-1] == "":
                lines.pop()
            lines.append("    }")
            lines.append("")
            continue
        key = signature_key(item["signature"])
        if dup[key] > 1:
            cname = problem_class_name(problem)
            lines.append(f"    public static class {cname} {{")
            lines.extend(["        " + x for x in javadoc(problem, name)])
            lines.extend(method_lines(item["signature"], 2))
            lines.append("    }")
            lines.append("")
        else:
            lines.extend(["    " + x for x in javadoc(problem, name)])
            lines.extend(method_lines(item["signature"], 1))
            lines.append("")
    if lines[-1] == "":
        lines.pop()
    lines.append("}")
    code = "\n".join(lines) + "\n"
    (SRC / f"{name}.java").write_text(code, encoding="utf-8")
    return code

assigned = []
for ids in EXISTING.values():
    assigned.extend(ids)
for items in CHAPTERS.values():
    assigned.extend(item["id"] for item in items)
missing = [x for x in ALL_IDS if x not in assigned]
dup = sorted({x for x, c in Counter(assigned).items() if c > 1})
if missing or dup:
    raise SystemExit(f"coverage error missing={missing} dup={dup}")

chapter_code = OrderedDict((name, write_chapter(name, items)) for name, items in CHAPTERS.items())

md = ["# 章节划分总览", ""]
for name, ids in EXISTING.items():
    md.append("- （已有章节）" + name + "：" + "、".join(f"{qid}. {QMAP[qid]['title']}" for qid in ids))
for name, items in CHAPTERS.items():
    md.append("- " + name + "：" + "、".join(f"{item['id']}. {QMAP[item['id']]['title']}" for item in items))
md.extend(["", "# 覆盖校验", "", f"- 总题数：{len(ALL_IDS)}", f"- 已有章节题数：{sum(len(v) for v in EXISTING.values())}", f"- 新生成章节题数：{sum(len(v) for v in CHAPTERS.values())}", "- 是否全部覆盖：是", "- 是否存在重复：否", "", "# Java 代码骨架", ""])
for name, code in chapter_code.items():
    md.extend([f"## {name}", "", "```java", code.rstrip(), "```", ""])
OUTPUT.write_text("\n".join(md), encoding="utf-8")
print(f"generated {len(CHAPTERS)} files")

