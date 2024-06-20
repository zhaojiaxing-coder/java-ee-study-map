package Demo1;

class Singleton{
    private static Singleton instance = new Singleton();// 单例对象在类加载的时候就会被创建并初始化
//      这种叫做饿汉式 因为在类加载的时候就创建了实例   "饿"
    public static Singleton getInstance() {
//        获取 实例对象
        return instance;
    }
    private Singleton(){
// 私有构造方法，防止外部通过new关键字创建对象
    }
}
public class T21 {
    public static void main(String[] args) {

    }
}
