package T5;

public class IllegalIndexException extends RuntimeException {
//    矩阵行号或列号非法异常类
    private String message;

    public IllegalIndexException(String message){
        super(message);
    }

    @Override
    public String toString() {
        return "IllegalIndexException: " + message;
    }
}
