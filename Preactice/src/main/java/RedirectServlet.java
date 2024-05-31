import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/*
         使用 doGet：当需要从服务器获取数据，并且该操作不会改变服务器状态时（如查询操作）。
         使用 doPost：当需要向服务器提交数据，并且该操作可能改变服务器状态时（如表单提交、文件上传）。

*/
//   重定向
@WebServlet("/redirect")
public class RedirectServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("https://gitee.com/");
    }
}
