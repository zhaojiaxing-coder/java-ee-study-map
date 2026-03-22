import java.util.*;

/**
 * 刷题定位：矩阵模拟、坐标推进和二维搜索。
 * 本章刷题顺序：基础遍历 -> 构造与旋转 -> 行列有序搜索 -> 记忆化搜索。
 */
public class 矩阵 {

    /**
     * 54. 螺旋矩阵
     * 力扣链接：<a href="https://leetcode.cn/problems/spiral-matrix/">54. 螺旋矩阵</a>
     * 核心思路：螺旋矩阵 这题可以从“矩阵”里的常见套路切入。矩阵题先定方向，再定状态：是按层模拟、按行列搜索，还是从每个格子做 DFS。相比一维数组，更容易错的是坐标更新、越界判断和是否重复访问。
     * 面试关注点：螺旋矩阵 常被追问边界推进顺序、方向切换条件，以及是否会重复访问同一个格子。
     * Tips：螺旋矩阵 的记忆点：先画坐标和方向，再写代码。
     */
    public List<Integer> spiralOrder(int[][] matrix) {
        return null;
    }

    /**
     * 100293. 顺时针打印矩阵
     * 力扣链接：<a href="https://leetcode.cn/problems/shun-shi-zhen-da-yin-ju-zhen-lcof/">100293. 顺时针打印矩阵</a>
     * 核心思路：顺时针打印矩阵 这题可以从“矩阵”里的常见套路切入。矩阵题先定方向，再定状态：是按层模拟、按行列搜索，还是从每个格子做 DFS。相比一维数组，更容易错的是坐标更新、越界判断和是否重复访问。
     * 面试关注点：顺时针打印矩阵 常被追问边界推进顺序、方向切换条件，以及是否会重复访问同一个格子。
     * Tips：顺时针打印矩阵 的记忆点：先画坐标和方向，再写代码。
     */
    public int[] spiralArray(int[][] array) {
        return new int[0];
    }

    /**
     * 59. 螺旋矩阵 II
     * 力扣链接：<a href="https://leetcode.cn/problems/spiral-matrix-ii/">59. 螺旋矩阵 II</a>
     * 核心思路：螺旋矩阵 II 这题可以从“矩阵”里的常见套路切入。矩阵题先定方向，再定状态：是按层模拟、按行列搜索，还是从每个格子做 DFS。相比一维数组，更容易错的是坐标更新、越界判断和是否重复访问。
     * 面试关注点：螺旋矩阵 II 常被追问边界推进顺序、方向切换条件，以及是否会重复访问同一个格子。
     * Tips：螺旋矩阵 II 的记忆点：先画坐标和方向，再写代码。
     */
    public int[][] generateMatrix(int n) {
        return new int[0][0];
    }

    /**
     * 48. 旋转图像
     * 力扣链接：<a href="https://leetcode.cn/problems/rotate-image/">48. 旋转图像</a>
     * 核心思路：旋转图像 这题可以从“矩阵”里的常见套路切入。矩阵题先定方向，再定状态：是按层模拟、按行列搜索，还是从每个格子做 DFS。相比一维数组，更容易错的是坐标更新、越界判断和是否重复访问。
     * 面试关注点：旋转图像 这题面试里常追问行列边界、访问标记、方向数组和起点选择，以及为什么当前写法能稳定达到题目要求的复杂度。
     * Tips：旋转图像 的记忆点：先画坐标和方向，再写代码。
     */
    public void rotate(int[][] matrix) {
    }

    /**
     * 498. 对角线遍历
     * 力扣链接：<a href="https://leetcode.cn/problems/diagonal-traverse/">498. 对角线遍历</a>
     * 核心思路：对角线遍历 这题可以从“矩阵”里的常见套路切入。矩阵题先定方向，再定状态：是按层模拟、按行列搜索，还是从每个格子做 DFS。相比一维数组，更容易错的是坐标更新、越界判断和是否重复访问。
     * 面试关注点：对角线遍历 常被追问边界推进顺序、方向切换条件，以及是否会重复访问同一个格子。
     * Tips：对角线遍历 的记忆点：先画坐标和方向，再写代码。
     */
    public int[] findDiagonalOrder(int[][] mat) {
        return new int[0];
    }

    /**
     * 100276. 二维数组中的查找
     * 力扣链接：<a href="https://leetcode.cn/problems/er-wei-shu-zu-zhong-de-cha-zhao-lcof/">100276. 二维数组中的查找</a>
     * 核心思路：二维数组中的查找 这题可以从“矩阵”里的常见套路切入。矩阵题先定方向，再定状态：是按层模拟、按行列搜索，还是从每个格子做 DFS。相比一维数组，更容易错的是坐标更新、越界判断和是否重复访问。
     * 面试关注点：起点为何这样选、行列单调性如何利用、越界退出条件是否明确。
     * Tips：二维数组中的查找 的记忆点：先画坐标和方向，再写代码。
     */
    public boolean findNumberIn2DArray(int[][] matrix, int target) {
        return false;
    }

    /**
     * 240. 搜索二维矩阵 II
     * 力扣链接：<a href="https://leetcode.cn/problems/search-a-2d-matrix-ii/">240. 搜索二维矩阵 II</a>
     * 核心思路：搜索二维矩阵 II 这题可以从“矩阵”里的常见套路切入。矩阵题先定方向，再定状态：是按层模拟、按行列搜索，还是从每个格子做 DFS。相比一维数组，更容易错的是坐标更新、越界判断和是否重复访问。
     * 面试关注点：起点为何这样选、行列单调性如何利用、越界退出条件是否明确。
     * Tips：搜索二维矩阵 II 的记忆点：先画坐标和方向，再写代码。
     */
    public boolean searchMatrix(int[][] matrix, int target) {
        return false;
    }

    /**
     * 329. 矩阵中的最长递增路径
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-increasing-path-in-a-matrix/">329. 矩阵中的最长递增路径</a>
     * 核心思路：矩阵中的最长递增路径如果每个点都暴力 DFS，会重复计算大量后缀路径。记忆化搜索的价值在于：每个格子的最优答案只算一次，之后直接复用。
     * 面试关注点：矩阵中的最长递增路径 常被追问边界推进顺序、方向切换条件，以及是否会重复访问同一个格子。
     * Tips：矩阵中的最长递增路径 的记忆点：先画坐标和方向，再写代码。
     */
    public int longestIncreasingPath(int[][] matrix) {
        return 0;
    }
}
