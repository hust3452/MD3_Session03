<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/10/21
  Time: 21:03
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background-color: #f0f2f5;
        padding: 40px;
    }

    form {
        max-width: 500px;
        margin: 0 auto;
        background-color: #ffffff;
        padding: 30px;
        border-radius: 10px;
        box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
        padding-left: 50px;
    }

    form label {
        display: block;
        margin-bottom: 10px;
        font-weight: bold;
        color: #333;
    }

    form input {
        width: 400px;
        padding: 10px;
        margin-bottom: 20px;
        border: 1px solid #ccc;
        border-radius: 5px;
        box-sizing: border-box;
        font-size: 14px;
    }

    form input[type="submit"] {
        background-color: #007BFF;
        color: white;
        border: none;
        cursor: pointer;
        transition: background-color 0.3s ease;
    }

    form input[type="submit"]:hover {
        background-color: #0056b3;
        width: 400px;
    }
</style>
<head>
    <title>Title</title>
</head>
<body>
<form action="<%=request.getContextPath()%>/ProductServlet?action=update" method="post">
    <label name="id">Add PJ Id</label>
    <input id="id" name="id">
    <label name="name">Add PJ Name</label>
    <input name="name" id="name">
    <label name="desc">Add PJ Description</label>
    <input name="desc" id="desc">
    <label name="image">Add PJ Image</label>
    <input name="image" id="image">
    <input type="submit" name="action" value="update">
</form>
</body>
</html>
