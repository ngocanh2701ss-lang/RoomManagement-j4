<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Ánh Baby
  Date: 7/4/2026
  Time: 7:38 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>Thêm phòng</h1>
    <form action="/phong/them" method="post">
        Tên phòng: <input type="text" name="tenPhong"> <br>
        Giá mỗi đêm: <input type="text" name="giaMoiDem"> <br>
        Con trong:
        Hoạt động: <input type="radio" name="conTrong" value="true">
        Không hoạt động: <input type="radio" name="conTrong" value="false"> <br>
        Ngày cập nhật: <input type="date" name="ngayCapNhat"> <br>
        Tên loại phòng:
          <select name="loaiPhongId">
              <c:forEach items="${listLoaiPhong}" var="lp">
                    <option value="${lp.id}" label="${lp.tenLoai}"></option>
              </c:forEach>
          </select>
        <br>
        <button>Save</button>

    </form>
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
</body>
</html>
