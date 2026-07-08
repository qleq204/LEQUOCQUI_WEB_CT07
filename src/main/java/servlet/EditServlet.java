package servlet;

import dao.RecordDAO;
import model.Record;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/edit")
public class EditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {

            String idStr = request.getParameter("id");

            if (idStr == null || idStr.trim().isEmpty()) {
                response.getWriter().println("Thiếu ID!");
                return;
            }

            int id = Integer.parseInt(idStr);

            RecordDAO dao = new RecordDAO();
            Record record = dao.getRecordById(id);

            System.out.println("Edit ID = " + id);

            if (record == null) {
                response.getWriter().println("Không tìm thấy sinh viên có ID = " + id);
                return;
            }

            request.setAttribute("record", record);
            request.getRequestDispatcher("/edit.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi khi mở trang Edit!");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {

            int id = Integer.parseInt(request.getParameter("id"));
            String stname = request.getParameter("stname");
            String course = request.getParameter("course");
            int fee = Integer.parseInt(request.getParameter("fee"));

            System.out.println("========== UPDATE ==========");
            System.out.println("ID      : " + id);
            System.out.println("Name    : " + stname);
            System.out.println("Course  : " + course);
            System.out.println("Fee     : " + fee);

            Record record = new Record(id, stname, course, fee);

            RecordDAO dao = new RecordDAO();

            boolean result = dao.updateRecord(record);

            System.out.println("Update Result = " + result);

            if (result) {

                // Hiển thị lại danh sách
                request.getRequestDispatcher("/index.jsp")
                       .forward(request, response);

            } else {

                response.getWriter().println("Cập nhật thất bại!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi khi cập nhật dữ liệu!");
        }
    }
}