package demo7;

import java.util.*;

class GraphMatrix {
    private int[][] adjMatrix; // 邻接矩阵
    private char[] vertices;   // 顶点
    private int vexnum;        // 顶点数

    // 构造函数，初始化邻接矩阵
    public GraphMatrix(int vexnum) {
        this.vexnum = vexnum;
        adjMatrix = new int[vexnum][vexnum];
        vertices = new char[vexnum];
    }

    // 设置顶点
    public void setVertex(int index, char data) {
        vertices[index] = data;
    }

    // 添加边
    public void addEdge(int i, int j) {
        adjMatrix[i][j] = 1;
        adjMatrix[j][i] = 1;
    }

    // 深度优先搜索查找简单路径
    public void dfsSimplePath(int start, int end) {
        boolean[] visited = new boolean[vexnum];
        Stack<Integer> stack = new Stack<>();
        dfsHelper(start, end, visited, stack);
    }

    private boolean dfsHelper(int current, int end, boolean[] visited, Stack<Integer> stack) {
        visited[current] = true;
        stack.push(current);

        if (current == end) {
            printPath(stack);
            return true;
        }

        for (int i = 0; i < vexnum; i++) {
            if (adjMatrix[current][i] == 1 && !visited[i]) {
                if (dfsHelper(i, end, visited, stack)) {
                    return true;
                }
            }
        }

        stack.pop(); // 回溯
        return false;
    }

    private void printPath(Stack<Integer> stack) {
        System.out.print("深度优先搜索简单路径: ");
        for (int vertex : stack) {
            System.out.print(vertices[vertex] + " ");
        }
        System.out.println();
    }

    // 广度优先搜索查找最短路径
    public void bfsShortestPath(int start, int end) {
        boolean[] visited = new boolean[vexnum]; // 访问标记
        int[] path = new int[vexnum];
        Arrays.fill(path, -1);

        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int top = queue.poll();

            for (int i = 0; i < vexnum; i++) {
                if (adjMatrix[top][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    path[i] = top;
                    queue.offer(i);

                    if (i == end) {
                        printShortestPath(path, start, end);
                        return;
                    }
                }
            }
        }

        System.out.println("使用广度优先搜索未找到路径。");
    }

    // 输出最短路径
    private void printShortestPath(int[] path, int start, int end) {
        Stack<Integer> stack = new Stack<>();
        for (int v = end; v != -1; v = path[v]) {
            stack.push(v);
        }

        System.out.print("广度优先搜索最短路径: ");
        while (!stack.isEmpty()) {
            System.out.print(vertices[stack.pop()] + " ");
        }
        System.out.println();
    }
}

public class MainMatrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GraphMatrix graph = new GraphMatrix(5);

        // 设置顶点
        graph.setVertex(0, 'A');
        graph.setVertex(1, 'B');
        graph.setVertex(2, 'C');
        graph.setVertex(3, 'D');
        graph.setVertex(4, 'E');

        // 添加边
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(2, 4);

        // 用户输入起始和结束顶点
        System.out.print("请输入起始顶点（A-E）: ");
        char startVertex = scanner.next().charAt(0);
        System.out.print("请输入结束顶点（A-E）: ");
        char endVertex = scanner.next().charAt(0);

        int start = startVertex - 'A';
        int end = endVertex - 'A';

        // 查找从起始顶点到结束顶点的简单路径和最短路径
        graph.dfsSimplePath(start, end); // 深度优先搜索简单路径
        graph.bfsShortestPath(start, end); // 广度优先搜索最短路径

        scanner.close();
    }
}

/*
       A
      / \
     B   C
      \ / \
       D   E
     */