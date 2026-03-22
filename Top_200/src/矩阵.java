import java.util.*;

/**
 * 刷题定位：矩阵模拟、坐标推进和二维搜索。
 * 本章刷题顺序：基础遍历 -> 构造与旋转 -> 行列有序搜索 -> 记忆化搜索。
 */
public class 矩阵 {

    // 基础遍历与构造

    /**
     * 54. 螺旋矩阵
     * 力扣链接：<a href="https://leetcode.cn/problems/spiral-matrix/">54. 螺旋矩阵</a>
     * 考察频率：248
     * 核心思路：螺旋遍历的核心是维护上、下、左、右四条边界，每走完一条边就把对应边界向内收缩。真正容易错的是收缩后要及时判断是否越界。
     * 面试关注点：四条边界各在什么时候收缩、单行单列时会不会重复访问、循环终止条件写在哪最稳。
     * Tips：按上右下左走一圈，走完一条边就缩对应边界。
     */
    public List<Integer> spiralOrder(int[][] matrix) {
        return null;
    }

    /**
     * 100293. 顺时针打印矩阵
     * 力扣链接：<a href="https://leetcode.cn/problems/shun-shi-zhen-da-yin-ju-zhen-lcof/">100293. 顺时针打印矩阵</a>
     * 考察频率：25
     * 核心思路：螺旋遍历的核心是维护上、下、左、右四条边界，每走完一条边就把对应边界向内收缩。真正容易错的是收缩后要及时判断是否越界。
     * 面试关注点：四条边界各在什么时候收缩、单行单列时会不会重复访问、循环终止条件写在哪最稳。
     * Tips：按上右下左走一圈，走完一条边就缩对应边界。
     */
    public int[] spiralArray(int[][] array) {
        return new int[0];
    }

    /**
     * 59. 螺旋矩阵 II
     * 力扣链接：<a href="https://leetcode.cn/problems/spiral-matrix-ii/">59. 螺旋矩阵 II</a>
     * 考察频率：41
     * 核心思路：这题和螺旋遍历正好相反，是按同样的边界推进顺序把数字一圈圈填进去。面试里要强调的是填完一条边后边界怎么移动。
     * 面试关注点：四条边界各在什么时候收缩、单行单列时会不会重复访问、循环终止条件写在哪最稳。
     * Tips：螺旋矩阵 II 就是把遍历改成填数。
     */
    public int[][] generateMatrix(int n) {
        return new int[0][0];
    }

    /**
     * 48. 旋转图像
     * 力扣链接：<a href="https://leetcode.cn/problems/rotate-image/">48. 旋转图像</a>
     * 考察频率：82
     * 核心思路：原地旋转矩阵最常见的解释是先转置，再把每一行左右翻转。这样做的好处是每一步都很局部，且不需要额外矩阵。
     * 面试关注点：转置和翻转的顺序能否互换、原地交换时是否会重复处理元素、奇数阶矩阵中心点如何自然保留。
     * Tips：原地旋转矩阵先转置，再左右翻。
     */
    public void rotate(int[][] matrix) {
    }

    /**
     * 498. 对角线遍历
     * 力扣链接：<a href="https://leetcode.cn/problems/diagonal-traverse/">498. 对角线遍历</a>
     * 考察频率：47
     * 核心思路：对角线遍历本质是沿右上和左下两个方向交替推进。写这题时比路线本身更重要的是把撞边后的换向规则讲清楚。
     * 面试关注点：方向切换触发条件、撞到上下左右边界后该落到哪一个新起点、边界判断顺序是否会漏格子。
     * Tips：对角线题关键不是走法，是撞边后的换向。
     */
    public int[] findDiagonalOrder(int[][] mat) {
        return new int[0];
    }

    // 二维搜索

    /**
     * 100276. 二维数组中的查找
     * 力扣链接：<a href="https://leetcode.cn/problems/er-wei-shu-zu-zhong-de-cha-zhao-lcof/">100276. 二维数组中的查找</a>
     * 考察频率：35
     * 核心思路：行列都单调时，从右上角或左下角出发最自然。每一步都能排除一整行或一整列，所以不会退回去重复搜索。
     * 面试关注点：起点为何这样选、行列单调性如何利用、越界退出条件是否明确。
     * Tips：行列有序矩阵优先从右上角出发。
     */
    public boolean findNumberIn2DArray(int[][] matrix, int target) {
        return false;
    }

    /**
     * 240. 搜索二维矩阵 II
     * 力扣链接：<a href="https://leetcode.cn/problems/search-a-2d-matrix-ii/">240. 搜索二维矩阵 II</a>
     * 考察频率：82
     * 核心思路：行列都单调时，从右上角或左下角出发最自然。每一步都能排除一整行或一整列，所以不会退回去重复搜索。
     * 面试关注点：起点为何这样选、行列单调性如何利用、越界退出条件是否明确。
     * Tips：行列有序矩阵优先从右上角出发。
     */
    public boolean searchMatrix(int[][] matrix, int target) {
        return false;
    }

    // 记忆化搜索

    /**
     * 329. 矩阵中的最长递增路径
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-increasing-path-in-a-matrix/">329. 矩阵中的最长递增路径</a>
     * 考察频率：41
     * 核心思路：矩阵中的最长递增路径如果每个点都暴力 DFS，会重复计算大量后缀路径。记忆化搜索的价值在于：每个格子的最优答案只算一次，之后直接复用。
     * 面试关注点：记忆化数组里到底存什么、为什么每个格子只会被真正搜索一次、四方向转移时如何防止回头。
     * Tips：记忆化 DFS 里，每个格子只真正算一次，别把它写成重复暴搜。
     */
    public int longestIncreasingPath(int[][] matrix) {
        return 0;
    }
}
