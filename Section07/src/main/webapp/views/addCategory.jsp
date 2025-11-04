<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/11/03
  Time: 20:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form>
    <h1>Thêm Mới Danh Mục</h1>
    <label for="name">Name:</label><br>
    <input id="name" name="name"><br>
    <label for="description">Description:</label><br>
    <input id="description" name="description"><br>

    <div>
        <label>Status</label>
        <input type="radio" id="status" name="status" value="true">
        <label for="status">have</label>
        <input type="radio" id="notstatus" name="status" value="not">
        <label for="notstatus">not</label>
    </div>

    <input type="submit" value="Add">
    <a href="">Return</a>

</form>


</body>
</html>
