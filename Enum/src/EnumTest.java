/**
 * @ClassName TestEnum
 * @Description 枚举
 * @Author ZJX
 * @Date 2024/8/12 7:30
 * @Version 1.0
 */


//默认继承于枚举类
public enum EnumTest {
    //    优点：将常量组织起来统一进行管理
//    场景：错误状态码，消息类型，颜色的划分，状态机等等...

//    枚举对象
    RED, BLUE, BLACK;

//    枚举的构造方法 默认是私有的
    EnumTest() {

    }

    public static void main(String[] args) {
        EnumTest c = BLUE;
        switch (c){
            case RED:
                System.out.println("red");
                break;
            case BLUE:
                System.out.println("blue");
                break;
            case BLACK:
                System.out.println("black");
                break;
            default:
                System.out.println("black");
        }
    }
}
