package servlet;

import dao.RecordDAO;
import model.Record;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("studentName");
        String course = request.getParameter("course");
        String feeText = request.getParameter("fee");

        int fee = 0;

        try {
            fee = Integer.parseInt(feeText);
        } catch (Exception e) {
            e.printStackTrace();
        }

        Record record = new Record();

        record.SetStname(name);
        record.SetCourse(course);
        record.SetFee(fee);

        RecordDAO dao = new RecordDAO();

        boolean check = dao.insertRecord(record);

        System.out.println("Insert Result = " + check);

        // Chuyển về trang index.jsp
        request.getRequestDispatcher("/index.jsp")
               .forward(request, response);
    }
}