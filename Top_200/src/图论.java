/**
 * 刷题定位：网格 DFS/BFS 与课程表类拓扑排序。
 * 本章刷题顺序：网格连通块 -> 拓扑判环 -> 输出拓扑序。
 */
public class 图论 {

    // 网格 DFS/BFS

    /**
     * 200. 岛屿数量
     * 力扣链接：<a href="https://leetcode.cn/problems/number-of-islands/">200. 岛屿数量</a>
     * 考察频率：309
     * 核心思路：岛屿题的母做法就是从每个未访问陆地出发做一次 DFS 或 BFS，把整块连通陆地全部淹掉。触发搜索的次数就是岛屿个数。
     * 面试关注点：访问标记是单独数组还是原地修改、DFS/BFS 触发次数和岛屿个数为什么等价、边界越界如何统一处理。
     * Tips：每触发一次 flood fill，就数到一座岛。
     */
    public int numIslands(char[][] grid) {
        return 0;
    }

    /**
     * 695. 岛屿的最大面积
     * 力扣链接：<a href="https://leetcode.cn/problems/max-area-of-island/">695. 岛屿的最大面积</a>
     * 考察频率：86
     * 核心思路：和岛屿数量相比，这题多了一个“每次搜索顺手统计连通块大小”。因此核心不变，差别只是 DFS 返回值从布尔变成面积累加。
     * 面试关注点：每次 flood fill 返回的面积如何累计、访问过的陆地怎样避免重复计数、最大值更新时机放在哪里。
     * Tips：DFS 一次搜完一整块，顺手把面积加出来。
     */
    public int maxAreaOfIsland(int[][] grid) {
        return 0;
    }

    // 拓扑判环

    /**
     * 207. 课程表
     * 力扣链接：<a href="https://leetcode.cn/problems/course-schedule/">207. 课程表</a>
     * 考察频率：61
     * 核心思路：这类题本质是有向图判环。无论用入度拓扑还是 DFS 染色，关键都是把“当前路径上再次遇到节点”解释成存在循环依赖。
     * 面试关注点：是用入度拓扑还是 DFS 染色判环、状态数组三色分别代表什么、为什么出现回边就能说明有环。
     * Tips：图里判环，要么看拓扑能不能做完，要么看 DFS 有没有回边。
     */
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        return false;
    }

    /**
     * 99990023. 检测循环依赖
     * 力扣链接：无
     * 考察频率：45
     * 核心思路：这类题本质是有向图判环。无论用入度拓扑还是 DFS 染色，关键都是把“当前路径上再次遇到节点”解释成存在循环依赖。
     * 面试关注点：是用入度拓扑还是 DFS 染色判环、状态数组三色分别代表什么、为什么出现回边就能说明有环。
     * Tips：图里判环，要么看拓扑能不能做完，要么看 DFS 有没有回边。
     */
    public boolean detectCycle(int numCourses, int[][] dependencies) {
        return false;
    }

    // 输出拓扑序

    /**
     * 210. 课程表 II
     * 力扣链接：<a href="https://leetcode.cn/problems/course-schedule-ii/">210. 课程表 II</a>
     * 考察频率：30
     * 核心思路：在课程表判环的基础上，这题还要输出一条合法拓扑序。也就是说除了判定能不能学完，还要把入度为 0 的出队顺序记录下来。
     * 面试关注点：拓扑排序结果长度为什么能用来判断是否有环、入度减到 0 的时机、输出顺序是否一定合法。
     * Tips：拓扑排序结果长度等于节点数，才说明无环。
     */
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        return new int[0];
    }
}
