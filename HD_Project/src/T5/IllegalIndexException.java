package T5;

public class IllegalIndexException {
//    矩阵行号或列号非法异常类
private String message;
    public IllegalIndexException(String message){
        this.message = message;
    }
    @Override
    public String toString() {
        return "IllegalIndexException: " + message;
    }
}
