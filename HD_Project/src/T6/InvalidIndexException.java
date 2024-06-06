package T6;

public class InvalidIndexException extends RuntimeException{
//    索引无效异常
    public InvalidIndexException() {
    }

    public InvalidIndexException (String message){
        super(message);
    }
}
