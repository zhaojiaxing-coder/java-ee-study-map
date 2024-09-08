package graph;

import java.util.Arrays;

/**
 * @ClassName GraphByMatrix
 * @Description 使用邻接矩阵来存储图
 * @Author ZJX
 * @Date 2024/9/8 19:01
 * @Version 1.0
 */
public class GraphByMatrix {
    private char[] arrayV;    // 顶点数组
    private int[][] matrix;   // 邻接矩阵 (二维数组)
    private boolean isDirect; // 是否为有向图

    public GraphByMatrix(int size,boolean isDirect) {
        this.arrayV = new char[size];
        matrix = new int[size][size];

        for (int i = 0; i < size; i++) {
            Arrays.fill(matrix[i],Constants.MAX);
        }

        this.isDirect = isDirect;
    }

//    初始化顶点数组
    public void initArrayV(char[] array){
        for (int i = 0; i < array.length; i++) {
            arrayV[i] = array[i];
        }
    }
}
