/**
 * 刷题定位：网格 DFS/BFS 与课程表类拓扑排序。
 * 本章刷题顺序：网格连通块 -> 拓扑判环 -> 输出拓扑序。
 */
public class 图论 {

    /**
     * 200. 岛屿数量
     * 力扣链接：<a href="https://leetcode.cn/problems/number-of-islands/">200. 岛屿数量</a>
     * 核心思路：岛屿数量 这题可以从“图论”里的常见套路切入。先把题目抽成点和边，再决定用 DFS、BFS 还是拓扑排序。访问标记设计得是否清楚，往往比代码长短更能体现你是不是真的懂。
     * 面试关注点：岛屿数量 常追问访问标记怎么设计、为什么不会重复遍历，以及有环或无环是如何被判出来的。
     * Tips：岛屿数量 的记忆点：先建模，再选遍历。
     */
    public int numIslands(char[][] grid) {
        return 0;
    }

    /**
     * 695. 岛屿的最大面积
     * 力扣链接：<a href="https://leetcode.cn/problems/max-area-of-island/">695. 岛屿的最大面积</a>
     * 核心思路：岛屿的最大面积 这题可以从“图论”里的常见套路切入。先把题目抽成点和边，再决定用 DFS、BFS 还是拓扑排序。访问标记设计得是否清楚，往往比代码长短更能体现你是不是真的懂。
     * 面试关注点：岛屿的最大面积 常追问访问标记怎么设计、为什么不会重复遍历，以及有环或无环是如何被判出来的。
     * Tips：岛屿的最大面积 的记忆点：先建模，再选遍历。
     */
    public int maxAreaOfIsland(int[][] grid) {
        return 0;
    }

    /**
     * 207. 课程表
     * 力扣链接：<a href="https://leetcode.cn/problems/course-schedule/">207. 课程表</a>
     * 核心思路：课程表 这题可以从“图论”里的常见套路切入。先把题目抽成点和边，再决定用 DFS、BFS 还是拓扑排序。访问标记设计得是否清楚，往往比代码长短更能体现你是不是真的懂。
     * 面试关注点：课程表 常追问访问标记怎么设计、为什么不会重复遍历，以及有环或无环是如何被判出来的。
     * Tips：课程表 的记忆点：先建模，再选遍历。
     */
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        return false;
    }

    /**
     * 99990023. 检测循环依赖
     * 力扣链接：无
     * 核心思路：检测循环依赖 这题可以从“图论”里的常见套路切入。先把题目抽成点和边，再决定用 DFS、BFS 还是拓扑排序。访问标记设计得是否清楚，往往比代码长短更能体现你是不是真的懂。
     * 面试关注点：检测循环依赖 常追问访问标记怎么设计、为什么不会重复遍历，以及有环或无环是如何被判出来的。
     * Tips：检测循环依赖 的记忆点：先建模，再选遍历。
     */
    public boolean detectCycle(int numCourses, int[][] dependencies) {
        return false;
    }

    /**
     * 210. 课程表 II
     * 力扣链接：<a href="https://leetcode.cn/problems/course-schedule-ii/">210. 课程表 II</a>
     * 核心思路：课程表 II 这题可以从“图论”里的常见套路切入。先把题目抽成点和边，再决定用 DFS、BFS 还是拓扑排序。访问标记设计得是否清楚，往往比代码长短更能体现你是不是真的懂。
     * 面试关注点：课程表 II 常追问访问标记怎么设计、为什么不会重复遍历，以及有环或无环是如何被判出来的。
     * Tips：课程表 II 的记忆点：先建模，再选遍历。
     */
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        return new int[0];
    }
}
