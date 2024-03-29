package T5;

public class IllegalArgumentException extends Throwable{
//    	矩阵行数或列数非法异常类
    private String message;
    public IllegalArgumentException(String message){
        this.message = message;
    }
    @Override
    public String toString() {
        return "IllegalArgumentException: " + message;
    }
}
