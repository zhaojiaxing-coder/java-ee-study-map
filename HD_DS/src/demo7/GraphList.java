package demo7;

import java.util.*;

public class GraphList {
    private Map<Integer, List<Integer>> adjList;  // 邻接表
    private boolean[] visited;                    // 访问标记
    private int vertices;                         // 顶点数量

    public GraphList(int vertices) {
        this.vertices = vertices;
        adjList = new HashMap<>();
        visited = new boolean[vertices];
        for (int i = 0; i < vertices; i++) {
            adjList.put(i, new ArrayList<>());
        }
    }

    // 添加边
    public void addEdge(int i, int j) {
        adjList.get(i).add(j);
        adjList.get(j).add(i);  // 无向图
    }

    // DFS 查找简单路径
    public List<Integer> findSimplePath(int start, int end) {
        Stack<Integer> path = new Stack<>();
        List<Integer> resultPath = new ArrayList<>();
        if (dfs(start, end, path)) {
            while (!path.isEmpty()) {
                resultPath.add(path.pop());
            }
        }
        Collections.reverse(resultPath);  // 倒序输出
        return resultPath;
    }

    // 深度优先搜索
    private boolean dfs(int current, int end, Stack<Integer> path) {
        visited[current] = true;
        path.push(current);

        if (current == end) {
            return true;
        }

        for (int neighbor : adjList.get(current)) {
            if (!visited[neighbor]) {
                if (dfs(neighbor, end, path)) {
                    return true;
                }
            }
        }

        path.pop();  // 回溯
        return false;
    }

    // BFS 查找最短路径
    public List<Integer> findShortestPath(int start, int end) {
        Queue<Integer> queue = new LinkedList<>();
        int[] previous = new int[vertices];  // 用于记录路径
        Arrays.fill(previous, -1);
        visited = new boolean[vertices];  // 重置访问标记

        queue.add(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int current = queue.poll();

            if (current == end) {
                break;
            }

            for (int neighbor : adjList.get(current)) {
                if (!visited[neighbor]) {
                    queue.add(neighbor);
                    visited[neighbor] = true;
                    previous[neighbor] = current;  // 记录前驱顶点
                }
            }
        }

        // 构建路径
        List<Integer> path = new ArrayList<>();
        for (int at = end; at != -1; at = previous[at]) {
            path.add(at);
        }
        Collections.reverse(path);  // 反转路径

        if (path.get(0) != start) {
            return Collections.emptyList();  // 未找到路径
        }

        return path;
    }

    public static void main(String[] args) {
        GraphList graph = new GraphList(6);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 5);

        System.out.println("DFS 简单路径: " + graph.findSimplePath(0, 5));
        System.out.println("BFS 最短路径: " + graph.findShortestPath(0, 5));
    }
      /*
         0
        / \
       1   2
        \ /
         3
         |
         4
         |
         5

       */

}
