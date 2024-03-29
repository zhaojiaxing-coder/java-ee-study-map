package T5;

public class MatrixMultiplicationException {
//    矩阵无法相乘异常类
private String message;
    public MatrixMultiplicationException(String message){
        this.message = message;
    }
    @Override
    public String toString() {
        return "MatrixMultiplication  : " + message;
    }
}
