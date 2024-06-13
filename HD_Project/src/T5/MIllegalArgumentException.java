package T5;
public class MIllegalArgumentException extends Throwable{
    //    	矩阵行数或列数非法异常类
    private String message;

    public MIllegalArgumentException(String message){
        super(message);
    }

    @Override
    public String toString() {
        return "IllegalArgumentException: " + message;
    }
}