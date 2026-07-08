<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.Record" %>

<%
Record r = (Record) request.getAttribute("record");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>
<base href="<%= request.getContextPath() %>/">
</head>

<body>

<h2>Edit Student</h2>

<form action="<%= request.getContextPath() %>/edit" method="post">

    <input
        type="hidden"
        name="id"
        value="<%=r.GetId()%>">

    <p>
        Student Name
        <br>
        <input
            type="text"
            name="stname"
            value="<%=r.GetStname()%>">
    </p>

    <p>
        Course
        <br>
        <input
            type="text"
            name="course"
            value="<%=r.GetCourse()%>">
    </p>

    <p>
        Fee
        <br>
        <input
            type="number"
            name="fee"
            value="<%=r.GetFee()%>">
    </p>

    <button type="submit">
        Update
    </button>

</form>

</body>
</html>