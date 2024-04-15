import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    /*
    *写服务器的主要逻辑
    * 1.读取请求并解析
    * 2.根据请求计算响应
    * 3.把响应返回给客户端
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        这个打印是显示在 tomcat 的控制台上 (服务端)
        System.out.println("hello world!");



        resp.getWriter().write("hello world!");//这个部分会被浏览器显示在页面上
    }
}
