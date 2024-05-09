package T2;

public class InvalidException extends RuntimeException {
//    自定义异常 通常继承于 RuntimeException

    public InvalidException(String s) {
        super(s);
    }

    public InvalidException() {
    }
}
