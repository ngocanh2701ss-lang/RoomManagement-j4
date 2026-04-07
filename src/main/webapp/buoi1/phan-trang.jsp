<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Ánh Baby
  Date: 8/4/2026
  Time: 4:33 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<table border="1">
    <thead>
    <tr>
        <th>Id</th>
        <th>Tên phòng</th>
        <th>Giá mỗi đêm</th>
        <th>Con trong</th>
        <th>Ngày cập nhật</th>
        <%--                <th>Loại phòng</th>--%>
        <th>Tên loại phòng</th>
        <th>Hành động</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${listPhong}" var="p">
        <tr>
            <td>${p.id}</td>
            <td>${p.tenPhong}</td>
            <td>${p.giaMoiDem}</td>
            <td>${p.conTrong  == true ? "1" : "0"}</td>
            <td>${p.ngayCapNhat}</td>
                <%--                        <td>${p.loaiPhong}</td>--%>
            <td>${p.loaiPhong.tenLoai}</td>
            <td>
                <a href="/phong/xoa?id=${p.id}">Xóa</a>
                <a href="/phong/view-update?id=${p.id}">view-update</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<a href="/phong/phan-trang?page=${page -1}">Prev</a>
<a href="/phong/phan-trang?page=${page +1}">Next</a>
</body>
</html>
