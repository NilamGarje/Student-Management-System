
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.List,java.util.Iterator,com.a2z.bean.Student"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Records</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f4f4;
        margin: 0;
        padding: 30px;
    }

    h1 {
        text-align: center;
        color: blue;
    }

    table {
        width: 80%;
        margin: 30px auto;
        border-collapse: collapse;
        background-color: white;
    }

    th, td {
        border: 1px solid #ccc;
        padding: 12px;
        text-align: center;
    }

    th {
        background-color: #007bff;
        color: white;
    }

    tr:nth-child(even) {
        background-color: #f2f2f2;
    }

    .message {
        color: red;
        text-align: center;
    }

    .action {
        color: blue;
        cursor: pointer;
    }
</style>

</head>
<body>

<h1>Student Records</h1>

<%
    List<Student> list = (List<Student>) request.getAttribute("list");

    if (list == null || list.isEmpty()) {
%>

    <h3 class="message">Record Not Available</h3>

<%
    } else {
%>

<table>
    <tr>
        <th>STUDENT ID</th>
        <th>STUDENT NAME</th>
        <th>STUDENT EMAIL</th>
        <th>STUDENT COURSE</th>
        <th>ACTION</th>
    </tr>

<%
        Iterator<Student> itr = list.iterator();

        while (itr.hasNext()) {
            Student s = itr.next();
%>

    <tr>
        <td><%= s.getId() %></td>
        <td><%= s.getName() %></td>
        <td><%= s.getEmail() %></td>
        <td><%= s.getCourse() %></td>
        <td class="action">Edit | Delete</td>
    </tr>

<%
        }
    }
%>

</table>

</body>
</html>
