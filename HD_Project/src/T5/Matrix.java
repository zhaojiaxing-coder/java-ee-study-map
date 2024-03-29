package T5;

import java.util.Arrays;

public class Matrix {
    double data[][];

    public Matrix(double[][] data) {
        this.data = data;
    }

    public Matrix(int rows, int cols) {
        data = new double[rows][cols];
    }

    public double getData(int row, int col) {
        return data[row][col];
    }

    // 设置矩阵中指定位置的元素值
    public void setData(int row, int col, double value) {
        data[row][col] = value;
    }

    // 获取矩阵的行数
    public int getRows() {
        return data.length;
    }

    // 获取矩阵的列数
    public int getCols() {
        return data[0].length;
    }

    public Matrix mulitiply(Matrix m){
//        计算两个矩阵的乘积
        int rowsA = this.getRows();
        int colsA = this.getCols();
        int colsB = m.getCols();

        Matrix result = new Matrix(rowsA,colsB);//创建对象
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                    double sum = 0;
                    for (int k = 0; k < colsA; k++) {
                        sum += this.getData(i, k) * m.getData(k, j);
                    }
                    result.setData(i, j, sum);
                }
            }
        return result;
    }

    public void print (){
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[0].length; j++) {
                System.out.print(data[i][j]+" ");
            }
            System.out.println();
        }
    }
}
