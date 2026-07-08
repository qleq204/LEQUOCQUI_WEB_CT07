package servlet;

import dao.UserDAO;
import model.User;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/login.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        System.out.println("==================================");
        System.out.println("LOGIN REQUEST");
        System.out.println("Username : " + username);
        System.out.println("Password : " + password);
        System.out.println("==================================");

        // Kiểm tra dữ liệu nhập
        if (username == null || username.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {

            request.setAttribute("error", "Vui lòng nhập đầy đủ Username và Password!");
            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
            return;
        }

        UserDAO dao = new UserDAO();
        User user = dao.checkLogin(username.trim(), password);

        if (user != null) {

            System.out.println(">>> LOGIN SUCCESS <<<");

            request.getSession().setAttribute("user", user);

            // Chuyển sang trang chính
            request.getRequestDispatcher("/index.jsp")
                   .forward(request, response);

        } else {

            System.out.println(">>> LOGIN FAILED <<<");

            request.setAttribute("error", "Sai username hoặc password!");
            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
        }
    }
}