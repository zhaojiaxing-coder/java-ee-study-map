package demo7;

import java.util.*;

class GraphList {
    // 图的邻接表，使用Map存储每个顶点以及其关联的边的列表
    private Map<Integer, List<Edge>> adjList;
    private int numVertices; // 顶点数量

    // 构造函数，初始化图
    public GraphList(int numVertices) {
        this.numVertices = numVertices;
        adjList = new HashMap<>();
        // 为每个顶点初始化一个空的边列表
        for (int i = 0; i < numVertices; i++) {
            adjList.put(i, new ArrayList<>());
        }
    }

    // 添加边的方法，包含起点、终点和权重
    public void addEdge(int start, int end, int weight) {
        adjList.get(start).add(new Edge(end, weight));
    }

    // 打印图的邻接表
    public void printGraph() {
        for (Map.Entry<Integer, List<Edge>> entry : adjList.entrySet()) {
            int vertex = entry.getKey();
            System.out.print(vertex + ": ");
            for (Edge edge : entry.getValue()) {
                System.out.print("(" + edge.end + ", " + edge.weight + ") ");
            }
            System.out.println();
        }
    }

    // 使用广度优先搜索（BFS）寻找从起点到终点的所有最短路径
    public List<List<Integer>> bfsAllShortestPaths(int start, int end) {
        Queue<List<Integer>> queue = new LinkedList<>(); // 队列用于存储路径
        List<List<Integer>> allPaths = new ArrayList<>(); // 存储所有最短路径
        int[] distance = new int[numVertices]; // 记录每个节点到起点的最短距离
        Arrays.fill(distance, Integer.MAX_VALUE); // 初始化距离为无穷大
        distance[start] = 0; // 起点到自己的距离为0

        // 初始化队列，将起点路径加入队列
        queue.offer(new ArrayList<>(Arrays.asList(start)));

        // 开始BFS遍历
        while (!queue.isEmpty()) {
            List<Integer> path = queue.poll(); // 获取队首的路径
            int lastVertex = path.get(path.size() - 1); // 取路径中的最后一个节点

            // 如果当前节点是终点，则将该路径加入到结果列表中
            if (lastVertex == end) {
                allPaths.add(new ArrayList<>(path));
                continue;
            }

            // 遍历邻接表中与当前节点相连的所有边
            for (Edge edge : adjList.get(lastVertex)) {
                // 如果发现更短或相等长度的路径，则更新距离并加入队列
                if (distance[edge.end] >= distance[lastVertex] + edge.weight) {
                    distance[edge.end] = distance[lastVertex] + edge.weight;
                    List<Integer> newPath = new ArrayList<>(path);
                    newPath.add(edge.end); // 将新的节点加入路径
                    queue.offer(newPath); // 将新路径加入队列
                }
            }
        }

        return allPaths; // 返回所有最短路径
    }

    // 边的内部类，包含终点和权重
    private static class Edge {
        int end; // 边的终点
        int weight; // 边的权重

        public Edge(int end, int weight) {
            this.end = end;
            this.weight = weight;
        }
    }

    // 主方法，用于测试GraphList类
    public static void main(String[] args) {
        GraphList graph = new GraphList(6);
        // 添加边
        graph.addEdge(0, 1, 1);
        graph.addEdge(0, 2, 1);
        graph.addEdge(1, 3, 1);
        graph.addEdge(2, 3, 1);
        graph.addEdge(3, 4, 1);
        graph.addEdge(4, 5, 1);
        graph.addEdge(3, 5, 1);

        // 打印图的邻接表
        graph.printGraph();
        // 查找所有从0到5的最短路径
        List<List<Integer>> shortestPaths = graph.bfsAllShortestPaths(0, 5);
        System.out.println("从 0 到 5 的所有最短路径:");
        // 输出所有最短路径
        for (List<Integer> path : shortestPaths) {
            System.out.println(path);
        }
    }
}

/*
    图的结构：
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
