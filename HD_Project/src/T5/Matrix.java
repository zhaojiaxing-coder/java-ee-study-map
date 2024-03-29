package T5;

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

    }

}
