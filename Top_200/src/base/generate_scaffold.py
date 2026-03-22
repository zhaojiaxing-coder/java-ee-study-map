import pathlib
import re
from collections import OrderedDict, Counter

ROOT = pathlib.Path(r"D:\Program Files\Git_JavaEE_Code\java-ee_-test_-code\Top_200")
QPATH = pathlib.Path(r"D:\Program Files\Git_JavaEE_Code\java-ee_-test_-code\codetop-rush\questions.md")
SRC = ROOT / "src"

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
        {"id": 155, "type": "design", "members": ["public 最小栈()", "public void push(int val)", "public void pop()", "public int top()", "public int getMin()"]},
        {"id": 232, "type": "design", "members": ["public 用栈实现队列()", "public void push(int x)", "public int pop()", "public int peek()", "public boolean empty()"]},
        {"id": 100273, "type": "design", "members": ["public 用两个栈实现队列()", "public void appendTail(int value)", "public int deleteHead()"]},
        {"id": 225, "type": "design", "members": ["public 用队列实现栈()", "public void push(int x)", "public int pop()", "public int top()", "public boolean empty()"]},
        {"id": 208, "type": "design", "members": ["public 实现Trie前缀树()", "public void insert(String word)", "public boolean search(String word)", "public boolean startsWith(String prefix)"]},
        {"id": 384, "type": "design", "members": ["public 打乱数组(int[] nums)", "public int[] reset()", "public int[] shuffle()"]},
        {"id": 295, "type": "design", "members": ["public 数据流的中位数()", "public void addNum(int num)", "public double findMedian()"]},
        {"id": 146, "type": "design", "members": ["public LRU缓存机制(int capacity)", "public int get(int key)", "public void put(int key, int value)"]},
        {"id": 460, "type": "design", "members": ["public LFU缓存(int capacity)", "public int get(int key)", "public void put(int key, int value)"]},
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

CHAPTER_SECTIONS = {
    "数组与双指针": [
        ("基础双指针与原地操作", [125, 88, 26, 283, 100291, 75]),
        ("相向夹逼与排序枚举", [11, 15, 16, 611]),
        ("进阶数组技巧", [189, 31, 42, 41]),
    ],
    "滑动窗口": [
        ("基础窗口模板", [3, 209, 1046]),
        ("进阶窗口题", [76, 239, 395]),
    ],
    "字符串": [
        ("基础模拟与比较", [14, 415, 43, 151, 165, 8]),
        ("字符串进阶", [5, 468, 316]),
    ],
    "栈与队列": [
        ("基础栈题", [20, 71, 394]),
        ("计算与单调栈", [227, 224, 739, 402, 84, 85]),
        ("括号进阶", [678, 32]),
    ],
    "二分查找": [
        ("标准二分与边界二分", [792, 69, 34]),
        ("变形二分", [74, 153, 33, 162]),
        ("值域与分割线二分", [287, 4]),
    ],
    "矩阵": [
        ("基础遍历与构造", [54, 100293, 59, 48, 498]),
        ("二维搜索", [100276, 240]),
        ("记忆化搜索", [329]),
    ],
    "二叉树": [
        ("基础遍历与层序", [104, 94, 144, 145, 102, 103]),
        ("基础性质与变换", [101, 226, 100288]),
        ("构造与序列化", [105, 106, 297]),
        ("路径与树形信息", [112, 129, 113, 110, 543, 199, 662, 998]),
        ("二叉搜索树专题", [98, 230, 100333, 450, 100305, 96]),
        ("综合高频题", [236, 572, 100287, 114, 124]),
    ],
    "图论": [
        ("网格 DFS/BFS", [200, 695]),
        ("拓扑判环", [207, 99990023]),
        ("输出拓扑序", [210]),
    ],
    "回溯": [
        ("枚举型回溯", [78, 46, 47]),
        ("组合与切分", [39, 40, 22, 93]),
        ("搜索型回溯", [79, 51, 679]),
    ],
    "股票问题": [
        ("状态机基础递进", [121, 122, 123]),
    ],
    "贪心": [
        ("可达性与步数", [55, 45]),
        ("局部选择", [134, 670]),
        ("复杂贪心", [135, 179]),
    ],
    "动态规划": [
        ("线性 DP 入门", [100274, 70, 100277, 53, 100304, 152, 198, 213]),
        ("路径型 DP", [62, 63, 64, 120, 221]),
        ("背包与计数", [279, 322, 518, 91, 139, 416]),
        ("序列型 DP", [300, 673, 718, 516, 1250]),
        ("字符串状态设计", [72, 97, 264, 10, 44]),
        ("困难状态转换", [923]),
    ],
    "堆": [
        ("TopK 模板", [215, 100301, 347]),
        ("调度与手写堆", [253, 99990006]),
    ],
    "排序与分治": [
        ("排序后处理", [56]),
        ("归并思想", [99990005, 100318]),
        ("快排分区", [99990004]),
    ],
    "设计题": [
        ("基础栈队列设计", [155, 232, 100273, 225]),
        ("Trie 与随机化", [208, 384, 903]),
        ("数据流与缓存", [295, 146, 460]),
    ],
    "数学与模拟": [
        ("基础数字处理", [7, 9, 136, 50, 99990009]),
        ("规律与递推", [400, 100343, 99990002]),
        ("字典序难题", [440]),
    ],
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
        text = "第" + text
    return text


def problem_class_name(problem, chapter=None):
    cname = sanitize_identifier(problem["title"])
    if chapter and cname == sanitize_identifier(chapter):
        cname += "题"
    return cname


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


def chapter_section_label(name, qid):
    for label, ids in CHAPTER_SECTIONS.get(name, []):
        if qid in ids:
            return label
    return None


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
    specific_core = {
        "验证回文串": "这题就是标准的相向双指针。左右指针跳过非字母数字字符后再比较，始终只关心真正参与判断的有效字符。",
        "调整数组顺序使奇数位于偶数前面": "这题适合用首尾双指针做原地划分。左边找偶数、右边找奇数，找到后交换，就能把奇数逐步换到前面去。",
        "盛最多水的容器": "容器题最关键的是证明为什么只移动短板。因为面积由短板决定，长板内缩只会让宽度变小，只有短板换高才可能变优。",
        "三数之和": "这题的主线是先排序，再固定一个数，把剩下两个数交给左右双指针。面试里重点不是暴力枚举，而是如何在移动指针时顺手完成去重。",
        "最接近的三数之和": "做法和三数之和同源，也是排序后固定一位再双指针夹逼。区别在于这题不收集答案集合，而是持续维护当前最接近 target 的和。",
        "有效三角形的个数": "先排序后固定最长边，另外两条边用双指针往中间夹。只要较短两边之和大于最长边，就能一次性结算一批合法组合。",
        "下一个排列": "这题不是乱试交换，而是先从后往前找到第一个下降点。再在后缀里找刚好比它大的最小值交换，最后把后缀翻成升序。",
        "字符串相乘": "这题本质就是把竖式乘法搬到数组里模拟。每一位乘积都会落到固定的两个位置，最后统一处理进位并清掉前导零。",
        "x 的平方根": "这题做的不是精确小数，而是找最大的 mid 使得 mid^2 <= x。只要这个单调条件定住，剩下就是标准边界二分。",
        "最大矩形": "二维最大矩形最自然的切法是逐行压缩成柱状图。每处理一行就把它转成一题新的 84，再用单调栈结算当前行能形成的最大面积。",
        "最长有效括号": "这题常见做法是用栈记录最近一个还没被匹配的位置。每次成功配对后，都可以用当前位置减去当前栈顶来更新最长合法长度。",
        "LRU缓存机制": "LRU 的目标是同时做到 `get` / `put` O(1)。因此一定要把“按 key 直达节点”和“按最近使用顺序调整位置”这两件事拆给哈希表和双向链表分别处理。",
    }
    if title in specific_core:
        return specific_core[title]
    if title == "最长公共前缀":
        return "这题最稳的切入点是把答案当成一个不断收缩的前缀。每比较一条新字符串，就把当前前缀缩到仍然匹配的位置，最后剩下的就是公共部分。"
    if title == "无重复字符的最长子串":
        return "这题是滑动窗口母题。右指针负责扩张窗口，左指针负责在出现重复字符时收缩，整个过程始终维护“窗口内无重复”这个不变量。"
    if title == "长度最小的子数组":
        return "因为数组元素为正，窗口和随着右扩只会增大，所以一旦达到 target 就可以立即收缩左边界。面试里核心是解释为什么这种收缩不会漏掉更短答案。"
    if title == "最大连续1的个数 III":
        return "把题目转成“窗口里最多允许出现 k 个 0”。只要 0 的数量超预算就缩左边界，窗口长度的最大值就是答案。"
    if title == "有效的括号":
        return "括号匹配最自然的做法就是让左括号入栈，遇到右括号时检查栈顶是否能配对。这个过程本质上是在验证最近未匹配左括号的顺序。"
    if title == "简化路径":
        return "Unix 路径题的关键不是字符串拼接，而是把每一段目录名当成 token 处理。普通目录入栈，`.` 直接跳过，`..` 就回退上一级。"
    if title == "字符串解码":
        return "这题本质是带倍数的括号展开。面试里常用两个栈或一个栈存现场，遇到 `[` 记状态，遇到 `]` 再把当前字符串按倍数拼回上一层。"
    if title == "每日温度":
        return "这题适合用单调递减栈存还没找到更高温度的位置。当前温度一旦更高，就能顺手把之前一批位置的答案全部结算。"
    if title == "有效的括号字符串":
        return "这题难点在于 `*` 既可能当左括号、右括号，也可能为空。比起暴力搜索，更适合维护“可能的左括号数量区间”，一路贪心收缩。"
    if title == "二分查找":
        return "标准二分题的重点不是答案本身，而是先把循环不变量固定住。只要明确当前区间一定包含目标可能位置，边界更新就不会写乱。"
    if title == "在排序数组中查找元素的第一个和最后一个位置":
        return "这题本质是两次边界二分。先找左边界，再找右边界，用同一套模板分别逼近第一个大于等于 target 和第一个大于 target 的位置。"
    if title == "搜索二维矩阵":
        return "因为矩阵按行展开后仍然整体有序，可以直接把它看成一维有序数组做二分。关键是能快速在一维下标和二维坐标之间来回映射。"
    if title == "寻找旋转排序数组中的最小值":
        return "旋转数组题的关键在于利用至少一半区间仍然有序这个性质。通过比较 mid 和 right，就能判断最小值一定落在哪一边。"
    if title == "搜索旋转排序数组":
        return "这题比普通二分多一步：先判断哪一半有序，再看 target 是否落在有序半边。只要这个区间判断清楚，就还能保持对数复杂度。"
    if title == "寻找峰值":
        return "峰值题的切法是利用相邻元素不等带来的坡度信息。比较 mid 和右侧元素后，总能确定至少有一边一定存在峰值，因此可以安全舍弃另一半。"
    if title == "螺旋矩阵" or title == "顺时针打印矩阵":
        return "螺旋遍历的核心是维护上、下、左、右四条边界，每走完一条边就把对应边界向内收缩。真正容易错的是收缩后要及时判断是否越界。"
    if title == "螺旋矩阵 II":
        return "这题和螺旋遍历正好相反，是按同样的边界推进顺序把数字一圈圈填进去。面试里要强调的是填完一条边后边界怎么移动。"
    if title == "旋转图像":
        return "原地旋转矩阵最常见的解释是先转置，再把每一行左右翻转。这样做的好处是每一步都很局部，且不需要额外矩阵。"
    if title == "对角线遍历":
        return "对角线遍历本质是沿右上和左下两个方向交替推进。写这题时比路线本身更重要的是把撞边后的换向规则讲清楚。"
    if title == "二维数组中的查找" or title == "搜索二维矩阵 II":
        return "行列都单调时，从右上角或左下角出发最自然。每一步都能排除一整行或一整列，所以不会退回去重复搜索。"
    if title == "岛屿数量":
        return "岛屿题的母做法就是从每个未访问陆地出发做一次 DFS 或 BFS，把整块连通陆地全部淹掉。触发搜索的次数就是岛屿个数。"
    if title == "岛屿的最大面积":
        return "和岛屿数量相比，这题多了一个“每次搜索顺手统计连通块大小”。因此核心不变，差别只是 DFS 返回值从布尔变成面积累加。"
    if title == "课程表" or title == "检测循环依赖":
        return "这类题本质是有向图判环。无论用入度拓扑还是 DFS 染色，关键都是把“当前路径上再次遇到节点”解释成存在循环依赖。"
    if title == "课程表 II":
        return "在课程表判环的基础上，这题还要输出一条合法拓扑序。也就是说除了判定能不能学完，还要把入度为 0 的出队顺序记录下来。"
    if title == "子集":
        return "子集题最适合练回溯里的“选或不选”视角。每一层决定一个元素要不要放进当前路径，因此答案天然覆盖所有组合状态。"
    if title == "全排列":
        return "排列题和子集不同，重点在于“当前位置填谁”。因此面试里通常用 visited 数组记录哪些数已经被放进当前排列。"
    if title == "全排列 II":
        return "这题比全排列多了去重要求，所以排序后配合 visited 使用最稳。只有当前数和前一个数相同且前一个还没用过时，才需要剪枝跳过。"
    if title == "组合总和":
        return "组合总和的回溯树重点在于同一个数可以重复使用，所以递归继续向下时下标不用后移。排序后还能配合剩余和做提前剪枝。"
    if title == "组合总和 II":
        return "这题和组合总和的区别在于每个数只能用一次，且结果不能重复。面试里要把“同层去重”和“下层可继续递归”的边界区分清楚。"
    if title == "括号生成":
        return "括号生成的关键是始终维护一个合法前缀。左括号数量没用满就能放左括号，右括号数量只有小于左括号时才允许加入。"
    if title == "复原IP地址":
        return "这题适合按段回溯。每次切出 1 到 3 位作为一段，同时检查前导零和数值范围，段数凑够 4 且字符串刚好用完时才是合法答案。"
    if title == "单词搜索":
        return "棋盘搜索题的本质是带访问标记的 DFS。每走一步都必须同步校验字符、标记已用格子，并在回溯返回时把状态恢复。"
    if title == "N皇后":
        return "N 皇后最重要的是把约束检查降到 O(1)。列、主对角线和副对角线只要事先做好占用标记，每层就能快速判断当前位置能不能放皇后。"
    if title == "24 点游戏":
        return "这题不是固定顺序算表达式，而是每次从当前数字集合里任取两个数做四则运算，再把新结果放回去继续搜。关键是要处理浮点误差和交换律。"
    if title == "买卖股票的最佳时机":
        return "一次交易版本最适合先讲贪心式状态维护：一路记录历史最低买入价，并用当前价格去更新最大利润。这样其实就是最简化的状态机。"
    if title == "买卖股票的最佳时机 II":
        return "无限次交易版的核心是把所有上升段利润都吃掉。无论写成状态机还是贪心，实质都是把每次可获利的涨幅累加起来。"
    if title == "买卖股票的最佳时机 III":
        return "限制两次交易后，必须把状态拆成更细的“第几次持有 / 不持有”。面试里重点是说明为什么这些状态刚好覆盖了所有合法交易过程。"
    if title == "跳跃游戏":
        return "这题的贪心核心是一路维护当前最远可达位置。只要遍历过程中当前位置始终不超过这个最远边界，就说明还能继续往后跳。"
    if title == "跳跃游戏 II":
        return "和跳跃游戏相比，这题多了一个步数最小化。面试里常用按层扩展的贪心解释：当前步数能覆盖的区间走完时，再跳到下一层最远边界。"
    if title == "最大交换":
        return "这题的关键是尽量把更大的数字换到更高位。通常会先记录每个数字最后一次出现的位置，再从左到右找第一次可以获益的交换。"
    if title == "分发糖果":
        return "糖果题最稳的写法是两次遍历。先从左到右满足左规则，再从右到左补齐右规则，最后每个位置取两侧约束中的较大值。"
    if title == "斐波那契数列":
        return "这是线性 DP 的最入门母题。状态只依赖前两项，因此重点不在转移多复杂，而在于你能否把初始化和滚动优化讲清楚。"
    if title == "爬楼梯" or title == "青蛙跳台阶问题":
        return "这类题本质都是“最后一步从哪来”。一旦把最后一步拆成 1 级和 2 级，就会自然得到和斐波那契几乎一样的转移。"
    if title == "最大子数组和" or title == "连续子数组的最大和":
        return "这题的核心是定义“必须以当前位置结尾的最大和”。这样每一步只需要决定是接上前面的子数组，还是从当前数字重新开始。"
    if title == "乘积最大子数组":
        return "乘积题和求和题不同，负数会让最大最小互换。所以面试里要同时维护当前位置结尾的最大乘积和最小乘积。"
    if title == "不同路径" or title == "不同路径 II":
        return "路径型 DP 最重要的是先定义 `dp[i][j]` 表示走到当前格子的方案数。无障碍时来自上和左，有障碍时则直接把当前位置置零。"
    if title == "最小路径和":
        return "这题和不同路径的框架很像，只是“计数”改成了“取最小代价”。每个格子都从上方和左方的最优值转移而来，再加上当前权重。"
    if title == "三角形最小路径和":
        return "三角形 DP 的关键在于每个位置只会从上一层相邻的两个位置转移。面试里既可以自顶向下推，也可以自底向上原地收缩状态。"
    if title == "最大正方形":
        return "正方形题的亮点是状态只在当前位置为 1 时才有意义。`dp[i][j]` 取上、左、左上三者最小值再加一，代表以当前点为右下角的最大边长。"
    if title == "完全平方数":
        return "这题很像完全背包。每个平方数都可以重复使用，因此要思考的是组成总和 i 的最少数量能否由更小状态转移得到。"
    if title == "解码方法":
        return "解码题的核心是把当前位置看成“单独解码一位”或“和前一位合起来解码两位”。但这两个分支是否可行完全取决于字符是否合法。"
    if title == "单词拆分":
        return "这题的切法是让 `dp[i]` 表示前 i 个字符能否被合法拆开。之后枚举最后一个单词的起点，只要前缀可达且后缀在字典里即可转移。"
    if title == "分割等和子集":
        return "题目可以先转成 0/1 背包：看能否选出若干数恰好凑到总和的一半。这样原问题就从“分组”变成了“是否可达”。"
    if title == "最长递增子序列的个数":
        return "这题比 LIS 多维护一组“方案数”。当某个位置能接出更长序列时要覆盖长度和计数；若能接出同样长的序列，则只累加计数。"
    if title == "最长重复子数组":
        return "它和最长公共子序列最大的区别是要求连续，所以状态只能从左上角继承。只要当前两个元素不同，当前位置的连续长度就必须清零。"
    if title == "最长回文子序列":
        return "回文子序列的状态设计通常围绕区间展开。若两端字符相同，就把问题缩到内部区间；否则只能舍弃一端取更优结果。"
    if title == "最长公共子序列":
        return "LCS 是典型双序列 DP。两个字符相等时从左上角加一，不等时就在“舍弃 text1 当前字符”和“舍弃 text2 当前字符”之间取最大。"
    if title == "编辑距离":
        return "编辑距离的关键是把最后一步拆成插入、删除、替换三种操作。只要 `dp[i][j]` 的含义足够清楚，这三个来源就很好解释。"
    if title == "交错字符串":
        return "这题的状态要同时跟踪 s1 和 s2 已经用了多少字符。当前位只要能由 s1 或 s2 的某一方匹配出来，就说明这个状态可达。"
    if title == "丑数 II":
        return "丑数序列的关键不是试除，而是有序生成。用多个指针分别指向乘 2、乘 3、乘 5 的候选位置，每次取最小值推进即可。"
    if title == "正则表达式匹配" or title == "通配符匹配":
        return "这类匹配题难点不在遍历，而在状态含义和特殊字符规则。先把 `dp[i][j]` 定义成前缀是否匹配，再分别讨论普通字符和通配字符如何转移。"
    if title == "数组中的第K个最大元素":
        return "TopK 题的标准切法是维护一个大小为 k 的最小堆。堆顶始终代表当前前 k 大里最小的那个，因此新数字只在更大时才有资格进入堆。"
    if title == "最小的k个数":
        return "和第 K 大元素类似，这题的关键也是只维护真正需要的 k 个数。面试里通常会讲最大堆保留当前最小的 k 个值。"
    if title == "前 K 个高频元素":
        return "这题要先把“统计频次”和“筛出前 k 个”拆开。通常先用哈希表数频次，再用大小为 k 的最小堆按频次筛选最终答案。"
    if title == "会议室 II":
        return "这题的关键不是暴力比较区间重叠，而是把会议按开始时间排序，再用小根堆维护当前占用会议室里最早结束的那场会议。"
    if title == "合并区间":
        return "合并区间的第一步必须先按起点排序。之后线性扫描当前合并段，能接上就扩右边界，接不上就把上一段结算进答案。"
    if title == "数组中的逆序对":
        return "逆序对最经典的解法是归并排序。真正统计答案的时机发生在 merge 阶段：左边当前元素大于右边元素时，就能一次性贡献一批逆序对。"
    if title == "最小栈":
        return "设计最小栈的重点是让 `getMin` 也保持 O(1)。因此除了正常栈，还要同步维护一份到当前位置为止的最小值信息。"
    if title == "用栈实现队列" or title == "用两个栈实现队列":
        return "这类题的本质是用两个相反方向的容器完成顺序反转。一个负责接收新元素，另一个负责按队头顺序吐出老元素。"
    if title == "用队列实现栈":
        return "队列模拟栈的关键是把最新元素轮转到队头。这样虽然底层仍是 FIFO，但对外就能表现出 LIFO 的行为。"
    if title == "实现 Trie (前缀树)":
        return "Trie 的核心不是搜索本身，而是把公共前缀共享成树结构。插入和查询都只是沿着字符路径往下走，是否为完整单词再额外标记。"
    if title == "打乱数组":
        return "这题设计的关键是既要能恢复原数组，又要做到等概率打乱。面试里标准解法是保存原始数组副本，并用 Fisher-Yates 洗牌。"
    if title == "用 Rand7() 实现 Rand10()":
        return "这题不是硬凑公式，而是把 Rand7 组合成更大的等概率样本空间，再用拒绝采样丢掉多余区间。关键是保持每个结果等概率。"
    if title == "整数反转":
        return "整数反转本质是不断取末位并拼回新数。真正的难点在于每一步入位前都要先判断 32 位范围是否会溢出。"
    if title == "回文数":
        return "回文数最常见的面试写法不是整型转字符串，而是反转后一半数字。这样既能避免溢出，也能自然处理奇偶位数。"
    if title == "只出现一次的数字":
        return "这题的亮点是异或运算：相同数字会两两抵消，最终只剩那个只出现一次的数。它本质上是在利用位运算的交换律和自反性。"
    if title == "Pow(x, n)":
        return "快速幂的关键是把指数拆成二进制。每次把底数平方、指数右移，遇到当前二进制位为 1 时再把贡献乘进答案。"
    if title == "36进制加法":
        return "它和十进制字符串加法完全同构，只是进位基数变成 36，字符与数值之间需要先做一层映射。"
    if title == "第N个数字":
        return "这题不能一位一位往后数，而要先按位数分组。先确定第 n 位落在几位数区间，再定位到具体数字和该数字中的具体位置。"
    if title == "圆圈中最后剩下的数字":
        return "约瑟夫环更适合用递推而不是链表模拟。把规模从 n 缩到 n-1 后，答案位置只需要根据当前圈长做一次偏移换算。"
    if title == "圆环回原点问题":
        return "这题更像一个环上的状态转移。每走一步只能从相邻位置转移过来，因此很适合按步数逐层推进 DP。"
    if title == "求根到叶子节点数字之和":
        return "这题适合前序遍历一路携带当前路径形成的数值。每往下一层就把已有值乘 10 再加上当前节点值，到叶子时直接累加。"
    if title == "删除二叉搜索树中的节点":
        return "BST 删除的核心是分类讨论：删叶子、删单孩子节点都很直接，真正关键的是删双孩子节点时如何找到替代者并保持 BST 性质。"
    if title == "不同的二叉搜索树":
        return "这题不是在构造树，而是在计数。把每个数字当根时，左右子树方案数相互独立，相乘后再对所有根位置求和即可。"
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
    specific_focus = {
        "打家劫舍": "偷当前和不偷当前两种状态怎么转、`dp[i]` 到底代表前 i 家还是第 i 家、能否自然压缩成两个变量。",
        "打家劫舍 II": "成环后为什么必须拆成“选首不选尾”和“选尾不选首”两条线性子问题、边界只有一两间房时怎么处理。",
        "数据流的中位数": "两个堆各自维护哪一半数据、插入后先放哪边再平衡、奇偶长度下中位数如何读取。",
        "LRU缓存机制": "哈希表和双向链表各自承担什么职责、已有 key 更新时是否也要挪到头部、容量满时淘汰尾节点的顺序有没有写反。",
        "LFU缓存": "频次提升时节点如何从旧桶摘下并挂到新桶、同频次下如何维持最近最少使用、最小频次指针何时更新。",
        "调整数组顺序使奇数位于偶数前面": "奇偶判定条件怎么写最稳、左右指针各自何时停下、交换后是否需要继续移动，以及题目是否要求稳定顺序。",
        "有效三角形的个数": "为什么排序后可以固定最长边、满足条件时为何能一次性累加 `right - left`、复杂度如何从三重循环降到 O(n^2)。",
    }
    if title in specific_focus:
        return specific_focus[title]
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
    if title == "螺旋矩阵" or title == "顺时针打印矩阵" or title == "螺旋矩阵 II":
        return "四条边界各在什么时候收缩、单行单列时会不会重复访问、循环终止条件写在哪最稳。"
    if title == "旋转图像":
        return "转置和翻转的顺序能否互换、原地交换时是否会重复处理元素、奇数阶矩阵中心点如何自然保留。"
    if title == "对角线遍历":
        return "方向切换触发条件、撞到上下左右边界后该落到哪一个新起点、边界判断顺序是否会漏格子。"
    if title == "矩阵中的最长递增路径":
        return "记忆化数组里到底存什么、为什么每个格子只会被真正搜索一次、四方向转移时如何防止回头。"
    if title == "岛屿数量":
        return "访问标记是单独数组还是原地修改、DFS/BFS 触发次数和岛屿个数为什么等价、边界越界如何统一处理。"
    if title == "岛屿的最大面积":
        return "每次 flood fill 返回的面积如何累计、访问过的陆地怎样避免重复计数、最大值更新时机放在哪里。"
    if title == "课程表" or title == "检测循环依赖":
        return "是用入度拓扑还是 DFS 染色判环、状态数组三色分别代表什么、为什么出现回边就能说明有环。"
    if title == "课程表 II":
        return "拓扑排序结果长度为什么能用来判断是否有环、入度减到 0 的时机、输出顺序是否一定合法。"
    if title == "子集":
        return "每层递归对应的是起点还是某个元素的取舍、空集是否自然进入答案、如何保证不会重复选择前面的数。"
    if title == "全排列":
        return "visited 的语义、每层为什么要从全部元素里选、回溯撤销时机是否写对。"
    if title == "全排列 II":
        return "排序后同层去重条件为什么是“前一个没用过”、去重逻辑写错时会丢答案还是重复答案。"
    if title == "组合总和":
        return "同一个数可重复使用时下标是否后移、排序后剩余和剪枝放在哪里最有效。"
    if title == "组合总和 II":
        return "同层去重和树枝继续递归的边界、每个数只能用一次时下标如何推进。"
    if title == "括号生成":
        return "左括号和右括号数量约束是否始终合法、什么时候加入答案、有没有生成无效前缀的可能。"
    if title == "复原IP地址":
        return "每段长度和数值范围怎么剪枝、前导零是否合法、段数和剩余字符数是否匹配。"
    if title == "单词搜索":
        return "访问标记恢复时机、是否允许走回头路、起点枚举和深搜终止条件怎么配合。"
    if title == "N皇后":
        return "列和两条对角线的冲突检测是否做到 O(1)、行递归和列枚举的边界是否清晰。"
    if title == "24 点游戏":
        return "浮点误差阈值怎么设、加乘交换律能否剪枝、除法时如何避开 0。"
    if title == "买卖股票的最佳时机":
        return "最小买入价更新和利润更新的先后顺序、是否真只允许一次交易。"
    if title == "买卖股票的最佳时机 II":
        return "状态机和贪心两种解释是否都能自洽、连续上涨区间为什么可以直接累加。"
    if title == "买卖股票的最佳时机 III":
        return "四个状态怎么定义、初始化极小值为什么必要、两次交易之间的先后关系有没有写乱。"
    if title == "跳跃游戏":
        return "最远可达边界何时更新、如果当前位置已经越界为什么可以直接判失败。"
    if title == "跳跃游戏 II":
        return "当前步数覆盖区间和下一步最远边界分别代表什么、为什么走到区间末尾再加步数。"
    if title == "最大交换":
        return "最后一次出现位置为什么比第一次更有价值、第一次可获利交换为什么就是最优。"
    if title == "分发糖果":
        return "左右两次扫描各解决了哪一侧约束、最终为什么要取较大值而不是相加逻辑混写。"
    if title == "数组中的第K个最大元素":
        return "为什么维护大小为 k 的最小堆就够、堆顶和最终答案的关系、快选和堆解法如何权衡。"
    if title == "最小的k个数":
        return "为什么更适合用大小为 k 的最大堆、堆满后何时替换堆顶。"
    if title == "前 K 个高频元素":
        return "统计频次和筛 TopK 的职责是否分离、堆里到底存数字还是频次对、桶排序是否更优。"
    if title == "会议室 II":
        return "排序依据为什么必须是开始时间、堆顶结束时间何时可以复用会议室、最小会议室数与堆大小的关系。"
    if title == "合并区间":
        return "排序后当前区间与上一段的比较关系、边界相等是否视为可合并、答案入库时机。"
    if title == "数组中的逆序对":
        return "归并时为什么左边剩余元素能一次性形成多对逆序、统计和 merge 顺序是否会互相干扰。"
    if title == "最小栈":
        return "最小值栈是同步压栈还是按需压栈、相同最小值出栈时如何保持正确性。"
    if title == "用栈实现队列" or title == "用两个栈实现队列":
        return "什么时候需要把输入栈倒到输出栈、能否每次操作都倒、摊还复杂度为何仍是 O(1)。"
    if title == "用队列实现栈":
        return "单队列轮转和双队列写法的取舍、最新元素如何被维护到队头。"
    if title == "实现 Trie (前缀树)":
        return "节点里要不要存完整单词结束标记、搜索和 startsWith 为什么只差最后一步判定。"
    if title == "打乱数组":
        return "reset 如何保证返回原始顺序、shuffle 为什么必须做到等概率、随机交换区间如何选择。"
    if title == "用 Rand7() 实现 Rand10()":
        return "拒绝采样为什么不会破坏均匀性、丢弃区间怎么选、期望调用次数是否能解释。"
    if title == "整数反转":
        return "溢出判断必须放在入位前还是后、负数和正数边界是否统一处理。"
    if title == "回文数":
        return "为什么只反转一半就够、末尾为 0 的非 0 数为何可直接判 false。"
    if title == "只出现一次的数字":
        return "异或的交换律和自反性能否解释清楚、为什么不需要额外哈希表。"
    if title == "Pow(x, n)":
        return "n 为负数时如何处理、最小整型取反是否有溢出风险、循环和递归写法如何选择。"
    if title == "36进制加法":
        return "字符到数值的映射是否覆盖完整、进位和结果反转顺序是否正确。"
    if title == "第N个数字":
        return "位数分组如何扣减 n、最终落到哪一个数字和哪一位的换算有没有 off-by-one。"
    if title == "圆圈中最后剩下的数字":
        return "递推公式从 n-1 到 n 的下标偏移怎么推出来、0 下标和 1 下标有没有混。"
    if title == "圆环回原点问题":
        return "状态定义的是位置还是方向、环形下标如何取模、步数为 0 的初始状态是什么。"
    if title == "求根到叶子节点数字之和":
        return "路径数值是参数向下传还是返回值向上汇总、叶子节点判定条件、乘 10 加当前值的位置。"
    if title == "删除二叉搜索树中的节点":
        return "双孩子节点替换时选前驱还是后继、删除后 BST 性质如何保持、递归返回新子树根的语义。"
    if title == "不同的二叉搜索树":
        return "根节点枚举后左右子树方案数为什么相乘、区间 DP 和卡特兰数解释是否都能讲通。"
    if title in {"二叉树的最大深度", "二叉树的中序遍历", "二叉树的前序遍历", "二叉树的后序遍历"}:
        return "递归写法和迭代写法是否都能说明白、空节点基准放在哪里、访问当前节点的时机是否和题意一致。"
    if title in {"二叉树的层序遍历", "二叉树的锯齿形层次遍历"}:
        return "队列按层处理时当前层大小怎么固定、锯齿顺序是插入时处理还是事后反转。"
    if title in {"对称二叉树", "翻转二叉树", "二叉树的镜像"}:
        return "镜像关系比较的节点顺序、左右孩子交换时机、递归和迭代两种写法能否都解释。"
    if title in {"从前序与中序遍历序列构造二叉树", "从中序与后序遍历序列构造二叉树", "二叉树的序列化与反序列化"}:
        return "区间边界怎么切、根节点定位后左右子树长度如何确定、结构信息是否会在编码中丢失。"
    if title in {"路径总和", "路径总和 II", "求根到叶子节点数字之和"}:
        return "路径值是向下累加还是向上传回、叶子节点的判定条件、路径数组是否需要回溯撤销。"
    if title in {"平衡二叉树", "二叉树的直径", "二叉树中的最大路径和"}:
        return "递归返回值和全局答案各自代表什么、后序遍历为什么最合适、负贡献是否需要裁掉。"
    if title in {"二叉树的右视图", "二叉树最大宽度", "二叉树的完全性检验"}:
        return "层序遍历时每层该记录什么、宽度题的编号如何防止误算、见空节点后的处理规则。"
    if title in {"验证二叉搜索树", "二叉搜索树中第K小的元素", "二叉搜索树的第k大节点", "删除二叉搜索树中的节点", "二叉搜索树与双向链表", "不同的二叉搜索树"}:
        return "BST 的有序性到底被用在了哪里、中序遍历和上下界写法如何取舍、删除或转换时结构是否保持正确。"
    if title in {"二叉树的最近公共祖先", "另一个树的子树", "树的子结构", "二叉树展开为链表"}:
        return "递归函数到底返回节点、布尔值还是尾节点、子树关系判定和结果回传的语义是否统一。"
    if title in {"斐波那契数列", "爬楼梯", "青蛙跳台阶问题"}:
        return "初始状态写在哪、滚动变量更新顺序会不会覆盖旧值、n 很小时是否单独处理。"
    if title in {"最大子数组和", "连续子数组的最大和", "乘积最大子数组"}:
        return "状态是否明确限定为“以当前位置结尾”、负数或重开一段时状态怎么更新。"
    if title in {"不同路径", "不同路径 II", "最小路径和", "三角形最小路径和", "最大正方形"}:
        return "第一行第一列怎么初始化、当前位置来自哪些方向、二维 DP 能否安全压成一维。"
    if title in {"完全平方数", "零钱兑换", "零钱兑换 II", "分割等和子集"}:
        return "这是 0/1 背包还是完全背包、遍历顺序为什么这样写、计数型和最值型状态能不能混用。"
    if title in {"解码方法", "单词拆分"}:
        return "前缀状态如何定义、哪些子串是非法的、枚举切分点时有没有做无效转移。"
    if title in {"最长上升子序列", "最长递增子序列的个数", "最长重复子数组", "最长回文子序列", "最长公共子序列", "编辑距离", "交错字符串"}:
        return "状态维度为什么够用、相等和不等时分别从哪些来源转移、边界长度为 0 时如何初始化。"
    if title in {"丑数 II", "正则表达式匹配", "通配符匹配", "鸡蛋掉落"}:
        return "状态设计是否抓住了问题本质、特殊字符或多指针状态有没有遗漏、优化后的转移还能否自圆其说。"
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
    specific_tip = {
        "调整数组顺序使奇数位于偶数前面": "奇偶划分类题，先写“左找偶、右找奇、然后交换”。",
        "有效三角形的个数": "固定最长边后，`nums[left] + nums[right] > nums[i]` 就能一口气加上 `right - left`。",
        "二叉树的最大深度": "高度题返回值就是子树高度，别把“节点数”和“层数”混了。",
        "二叉树的中序遍历": "中序就是左根右，BST 题常靠它拿到有序序列。",
        "二叉树的前序遍历": "前序先处理根，构造树和序列化题里很常用。",
        "二叉树的后序遍历": "后序最适合先拿完左右子树信息，再回头处理当前节点。",
        "二叉树的层序遍历": "层序写 BFS 时先固定当前层 `size`，别边遍历边让层边界漂掉。",
        "二叉树的锯齿形层次遍历": "锯齿题别改 BFS 骨架，只改每层结果的写入方向。",
        "对称二叉树": "比较的是两棵镜像子树：左对右、右对左。",
        "翻转二叉树": "每到一个节点就交换左右孩子，动作很简单，递归顺序反而不关键。",
        "二叉树的镜像": "镜像题和翻转题本质同构，写熟一个就等于会另一个。",
        "从前序与中序遍历序列构造二叉树": "前序首元素就是根，关键是中序位置用来切左右区间。",
        "从中序与后序遍历序列构造二叉树": "后序末元素就是根，套路和 105 对称着记。",
        "二叉树的序列化与反序列化": "想无损还原结构，空节点占位绝对不能省。",
        "路径总和": "一路减 target，走到叶子时看剩余值是否恰好为 0。",
        "求根到叶子节点数字之和": "当前路径值一路乘 10 再加当前节点，叶子时直接结算。",
        "路径总和 II": "要收集整条路径就一定记得 `path.add` 和 `path.remove` 成对出现。",
        "平衡二叉树": "平衡判断放后序最顺，算高度时顺手就把不平衡剪掉。",
        "二叉树的直径": "更新答案看左右高度之和，返回父节点时只能带一条最长单臂。",
        "二叉树的右视图": "每层最后一个，或者 DFS 永远先看右边。",
        "二叉树最大宽度": "宽度题看的是完全二叉树编号差，不是这一层节点个数。",
        "二叉树的完全性检验": "层序里一旦见过空，后面就再也不能见到非空。",
        "验证二叉搜索树": "BST 校验要看整棵子树范围，不能只比父子。",
        "二叉搜索树中第K小的元素": "中序天然升序，第 k 个停下即可。",
        "二叉搜索树的第k大节点": "反向中序天然降序，第 cnt 次访问就是答案。",
        "删除二叉搜索树中的节点": "BST 删除最难的是双孩子节点，先记住“前驱/后继顶上来”。",
        "二叉搜索树与双向链表": "中序遍历顺序，正好就是双向链表从小到大的顺序。",
        "二叉树的最近公共祖先": "左右子树一边一个目标时，当前节点就是分叉点。",
        "另一个树的子树": "先枚举起点，再做同构匹配，别把两步递归揉在一起。",
        "树的子结构": "子结构和子树不一样，空树不算匹配成功。",
        "二叉树展开为链表": "展开后的链表顺序必须和先序遍历完全一致。",
        "二叉树中的最大路径和": "返回父节点的是单臂路径，更新全局时才能把左右两边都接上。",
        "不同的二叉搜索树": "卡特兰母题，枚举根节点后左右方案数相乘。",
        "二分查找": "先定区间语义，再写 `mid` 和收边界。",
        "x 的平方根": "别忘了题目要的是整数部分，也就是 floor。",
        "在排序数组中查找元素的第一个和最后一个位置": "边界题常常不是一次二分，而是左右边界各做一次。",
        "搜索二维矩阵": "把二维坐标映射成一维下标，题目就退化成普通二分。",
        "寻找旋转排序数组中的最小值": "看 `mid` 和 `right`，最小值在哪边就很清楚了。",
        "搜索旋转排序数组": "先判断哪一半有序，再判断 target 该不该留在这半边。",
        "寻找峰值": "比较坡度就够了，常用 `nums[mid]` 和 `nums[mid + 1]`。",
        "斐波那契数列": "母题先把 `dp[0]`、`dp[1]` 定死。",
        "爬楼梯": "最后一步只可能跨 1 阶或 2 阶。",
        "青蛙跳台阶问题": "它和爬楼梯同构，先看题目有没有额外取模要求。",
        "最大子数组和": "状态只关心“必须以 i 结尾”。",
        "连续子数组的最大和": "这题和 53 同构，LCR 版本别把状态和答案变量混了。",
        "乘积最大子数组": "负数会翻转大小，最大值和最小值要一起记。",
        "打家劫舍": "偷当前就必须跳过前一家。",
        "打家劫舍 II": "成环就拆成两段线性打家劫舍。",
        "不同路径": "首行首列先铺好，后面就是上加左。",
        "不同路径 II": "遇到障碍直接清零，别让它继续参与转移。",
        "最小路径和": "网格 DP 只是把“方案数”换成“最小代价”。",
        "三角形最小路径和": "每个点只看上一层相邻两格。",
        "最大正方形": "右下角状态，取上左左上最小值再加一。",
        "完全平方数": "把平方数当物品，就是完全背包。",
        "零钱兑换": "求最少硬币数，本质是最值型完全背包。",
        "零钱兑换 II": "求方案数时，遍历顺序不能写成排列数。",
        "解码方法": "单字符和双字符两条路，都要先判是否合法。",
        "单词拆分": "`dp[i]` 看前 i 个字符能不能拆开。",
        "分割等和子集": "先把题意改写成容量为 `sum / 2` 的 0/1 背包。",
        "最长上升子序列": "先会 O(n^2) DP，再补二分优化。",
        "最长递增子序列的个数": "长度和方案数要同步维护。",
        "最长重复子数组": "连续题只认左上角转移，一断就清零。",
        "最长回文子序列": "区间 DP 常从短区间往长区间推。",
        "最长公共子序列": "相等看左上，不等看上和左。",
        "编辑距离": "最后一步只可能是增、删、改。",
        "交错字符串": "当前字符由谁提供，状态就从谁那里转来。",
        "丑数 II": "三指针同步推进 2、3、5 三条候选链。",
        "正则表达式匹配": "`*` 绑定的是前一个字符，别单独理解。",
        "通配符匹配": "`?` 管一个字符，`*` 管空串或多字符。",
        "鸡蛋掉落": "反着想：m 次操作、k 个蛋最多能测多少层。",
        "数据流的中位数": "左大根、右小根，核心是两边数量平衡。",
        "LRU缓存机制": "哈希表管定位，双向链表管新旧顺序。",
        "LFU缓存": "LFU 难点不在 get/put，而在“频次桶 + 同频时序”这层组织。",
        "手撕归并排序": "归并题的价值都在 merge，分只是为了把问题拆小。",
        "手撕快速排序": "快排记住一件事：先分区，让基准值归位。",
        "加油站": "总油量先判可行，局部亏空就整段放弃。",
        "最大数": "比较的不是数值大小，而是 `a+b` 和 `b+a`。",
        "矩阵中的最长递增路径": "记忆化 DFS 里，每个格子只真正算一次，别把它写成重复暴搜。",
        "至少有K个重复字符的最长子串": "出现次数小于 k 的坏字符，往往就是分治切口。",
        "手撕堆排序": "先建堆，再把堆顶交换到尾部并持续缩堆。",
        "字典序的第K小数字": "别真从 1 数到 k，先数某个前缀整棵子树有多少节点。",
    }
    if title in specific_tip:
        return specific_tip[title]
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
    if title == "最长公共前缀":
        return "前缀题的套路就是“答案只会越来越短”。"
    if title == "长度最小的子数组":
        return "正数数组里，满足条件后就立刻缩左边。"
    if title == "螺旋矩阵" or title == "顺时针打印矩阵":
        return "按上右下左走一圈，走完一条边就缩对应边界。"
    if title == "螺旋矩阵 II":
        return "螺旋矩阵 II 就是把遍历改成填数。"
    if title == "旋转图像":
        return "原地旋转矩阵先转置，再左右翻。"
    if title == "对角线遍历":
        return "对角线题关键不是走法，是撞边后的换向。"
    if title == "二维数组中的查找" or title == "搜索二维矩阵 II":
        return "行列有序矩阵优先从右上角出发。"
    if title == "岛屿数量":
        return "每触发一次 flood fill，就数到一座岛。"
    if title == "岛屿的最大面积":
        return "DFS 一次搜完一整块，顺手把面积加出来。"
    if title == "课程表" or title == "检测循环依赖":
        return "图里判环，要么看拓扑能不能做完，要么看 DFS 有没有回边。"
    if title == "课程表 II":
        return "拓扑排序结果长度等于节点数，才说明无环。"
    if title == "子集":
        return "子集题最适合练“从当前位置往后选”。"
    if title == "全排列":
        return "排列题的关键是 visited。"
    if title == "全排列 II":
        return "全排列去重要记住“同层去重，前一个没用过才跳”。"
    if title == "组合总和":
        return "能重复选，下标不后移。"
    if title == "组合总和 II":
        return "不能重复选，下标必须后移，同层还要去重。"
    if title == "括号生成":
        return "任何时刻右括号数量都不能超过左括号。"
    if title == "复原IP地址":
        return "IP 题按段切，先卡前导零和 255。"
    if title == "单词搜索":
        return "棋盘回溯一定记得恢复现场。"
    if title == "N皇后":
        return "N 皇后核心是列和两条对角线占用表。"
    if title == "24 点游戏":
        return "每次拿两个数算出新结果，再把问题规模缩成 n-1。"
    if title == "买卖股票的最佳时机":
        return "一次交易就盯住历史最低价。"
    if title == "买卖股票的最佳时机 II":
        return "能赚钱的上涨段都吃掉。"
    if title == "买卖股票的最佳时机 III":
        return "两次交易就把状态拆成四格。"
    if title == "跳跃游戏":
        return "跳跃游戏就看最远边界能不能一路推过去。"
    if title == "跳跃游戏 II":
        return "跳跃游戏 II 把每一步看成扩一层覆盖区间。"
    if title == "最大交换":
        return "高位优先，第一次能换大就立刻换。"
    if title == "分发糖果":
        return "糖果题口诀：左看一遍，右看一遍。"
    if title == "数组中的第K个最大元素":
        return "TopK 题先想大小为 k 的堆。"
    if title == "最小的k个数":
        return "保留最小的 k 个数，通常维护一个大小为 k 的大根堆。"
    if title == "前 K 个高频元素":
        return "先数频次，再筛 TopK。"
    if title == "会议室 II":
        return "会议室题先按开始时间排，再盯最早结束时间。"
    if title == "合并区间":
        return "区间题先排序，再决定能不能接到上一段后面。"
    if title == "数组中的逆序对":
        return "逆序对统计最值钱的时机在 merge。"
    if title == "最小栈":
        return "最小栈一定要额外同步维护最小值。"
    if title == "用栈实现队列" or title == "用两个栈实现队列":
        return "输入栈收集，输出栈吐出，别每次都倒。"
    if title == "用队列实现栈":
        return "想模拟栈，就把最新元素轮转到队头。"
    if title == "实现 Trie (前缀树)":
        return "Trie 就是把公共前缀共享起来。"
    if title == "打乱数组":
        return "等概率打乱优先想 Fisher-Yates。"
    if title == "用 Rand7() 实现 Rand10()":
        return "Rand10 的关键不是公式，是拒绝采样。"
    if title == "整数反转":
        return "每次入位前先判溢出。"
    if title == "回文数":
        return "回文数不用全反转，反一半就够。"
    if title == "只出现一次的数字":
        return "异或一遍，答案自己会留下来。"
    if title == "Pow(x, n)":
        return "幂题默认先想快速幂。"
    if title == "36进制加法":
        return "本质还是竖式加法，只是进制改成 36。"
    if title == "第N个数字":
        return "先定位落在哪个长度段，再定位具体数字。"
    if title == "圆圈中最后剩下的数字":
        return "约瑟夫环优先写递推。"
    if title == "圆环回原点问题":
        return "环形走步题先定义“走了 i 步到位置 j 的方案数”。"
    if title == "求根到叶子节点数字之和":
        return "一路携带当前值，叶子时结算。"
    if title == "删除二叉搜索树中的节点":
        return "BST 删除最难的是双孩子节点。"
    if title == "不同的二叉搜索树":
        return "枚举根节点，左右方案数相乘。"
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
        f" * 考察频率：{problem['freq']}",
        f" * 核心思路：{infer_core(problem, chapter)}",
        f" * 面试关注点：{infer_focus(problem, chapter)}",
        f" * Tips：{infer_tip(problem, chapter)}",
        " */",
    ]


def write_chapter(name, items):
    dup = Counter(signature_key(item["signature"]) for item in items if item.get("type") != "design")
    lines = []
    seen_sections = set()
    if name in IMPORTS:
        lines.append(IMPORTS[name])
        lines.append("")
    lines.extend(chapter_comment(name))
    lines.append(f"public class {name} {{")
    lines.append("")
    for item in items:
        problem = QMAP[item["id"]]
        section_label = chapter_section_label(name, item["id"])
        if section_label and section_label not in seen_sections:
            lines.append(f"    // {section_label}")
            lines.append("")
            seen_sections.add(section_label)
        if item.get("type") == "design":
            cname = problem_class_name(problem, name)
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
            cname = problem_class_name(problem, name)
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

for name, items in CHAPTERS.items():
    write_chapter(name, items)
print(f"generated {len(CHAPTERS)} files")

