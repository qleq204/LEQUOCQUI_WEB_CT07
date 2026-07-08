package servlet;

import dao.RecordDAO;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {

            String idStr = request.getParameter("id");

            if (idStr == null || idStr.trim().isEmpty()) {
                response.getWriter().println("Thiếu ID cần xóa!");
                return;
            }

            int id = Integer.parseInt(idStr);

            RecordDAO dao = new RecordDAO();

            boolean result = dao.deleteRecord(id);

            System.out.println("========== DELETE ==========");
            System.out.println("Delete ID     : " + id);
            System.out.println("Delete Result : " + result);

            if (result) {
                request.getRequestDispatcher("/index.jsp")
                       .forward(request, response);
            } else {
                response.getWriter().println("Xóa thất bại! Không tìm thấy bản ghi.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi khi xóa dữ liệu!");
        }
    }
}