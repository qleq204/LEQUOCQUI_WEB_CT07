<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Record" %>
<%@ page import="dao.RecordDAO" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Register Form</title>
<base href="<%= request.getContextPath() %>/">

<style>
body{
    margin:0;
}

input{
    width:300px;
    height:30px;
}

label{
    display:block;
}

.form_group{
    margin-bottom:10px;
}

.bovien{
    border:1px solid blue;
}

table{
    border-collapse:collapse;
}

th{
    font-weight:bold;
    text-align:center;
}

td{
    padding:5px;
}
</style>

</head>
<body>

<!-- FORM NHẬP DỮ LIỆU -->
<div style="width:100%;display:flex;justify-content:center;">
    <div style="width:1000px;background:#eaf5d7;padding:20px;">

        <h1>Student Register Form</h1>

        <form action="<%= request.getContextPath() %>/student" method="post">

            <div class="form_group">
                <label>Student Name</label>
                <input
                    type="text"
                    name="studentName"
                    required>
            </div>

            <div class="form_group">
                <label>Course</label>
                <input
                    type="text"
                    name="course"
                    required>
            </div>

            <div class="form_group">
                <label>Fee</label>
                <input
                    type="number"
                    name="fee"
                    required>
            </div>

            <button type="submit">
                Submit
            </button>

        </form>

    </div>
</div>

<br>

<!-- DANH SÁCH SINH VIÊN -->
<div style="width:100%;display:flex;justify-content:center;">

    <div style="width:1000px;background:#f5f1d7;padding:20px;">

        <table class="bovien" width="100%">

            <tr>

                <th class="bovien">
                    Student Name
                </th>

                <th class="bovien">
                    Course
                </th>

                <th class="bovien">
                    Fee
                </th>

                <th class="bovien">
                    Edit
                </th>

                <th class="bovien">
                    Delete
                </th>

            </tr>

            <%
                RecordDAO dao = new RecordDAO();
                List<Record> list = dao.getAllRecords();

                if(list != null){
                    for(Record p : list){
            %>

            <tr>

                <td class="bovien">
                    <%= p.GetStname() %>
                </td>

                <td class="bovien">
                    <%= p.GetCourse() %>
                </td>

                <td class="bovien">
                    <%= p.GetFee() %>
                </td>

                <td class="bovien" align="center">

                    <a href="<%= request.getContextPath() %>/edit?id=<%= p.GetId() %>">
                        Edit
                    </a>

                </td>

                <td class="bovien" align="center">

                    <a
                        href="<%= request.getContextPath() %>/delete?id=<%= p.GetId() %>"
                        onclick="return confirm('Bạn có chắc muốn xóa không?');">
                        Delete
                    </a>

                </td>

            </tr>

            <%
                    }
                }
            %>

        </table>

    </div>

</div>

</body>
</html>