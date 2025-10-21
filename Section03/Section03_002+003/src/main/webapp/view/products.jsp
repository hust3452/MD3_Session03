<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/10/18
  Time: 16:28
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f4f4;
        padding: 20px;
    }

    h2 {
        text-align: center;
        color: #333;
    }

    table {
        width: 80%;
        margin: 0 auto;
        border-collapse: collapse;
        background-color: #fff;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }

    th, td {
        padding: 12px 15px;
        text-align: center;
        border: 1px solid #ddd;
    }

    thead {
        background-color: #007BFF;
        color: white;
    }

    tbody tr:nth-child(even) {
        background-color: #f9f9f9;
    }

    tbody tr:hover {
        background-color: #f1f1f1;
    }

    img {
        max-width: 100px;
        height: auto;
        border-radius: 5px;
    }
    a {
        display: inline-block;
        padding: 10px 16px;
        margin: 8px 0;
        background-color: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 6px;
        font-weight: bold;
        transition: background-color 0.3s ease;
    }
    a:hover {
        background-color: #0056b3;
    }
    </style>
<head>
    <title>Title</title>
</head>
<body>
<h2>List PJ</h2>
<table>
    <thead>
    <tr>
        <th>PJ ID</th>
        <th>PJ Name</th>
        <th>Description</th>
        <th>Image</th>
        <th>Action</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${listProduct}" var="Product" varStatus="loop">
        <tr>
            <td>${Product.id}</td>
            <td>${Product.name}</td>
            <td>${Product.desc}</td>
            <td><img src="${Product.image}" /></td>
            <td>
                <form action="<%=request.getContextPath()%>/ProductServlet" method="post">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="${Product.id}">
                    <button type="submit">Xóa</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<a href="view/addNewPj.jsp">Thêm mới dự án</a><br>
<a href="view/updatePj.jsp">Update thông tin</a>
</body>
</html>
