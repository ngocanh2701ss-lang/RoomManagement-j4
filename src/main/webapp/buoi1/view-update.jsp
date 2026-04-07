<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Ánh Baby
  Date: 7/4/2026
  Time: 7:50 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>SA=ửa phòng</h1>
<form action="/phong/sua" method="post">
  Id: <input type="text" name="id" value="${phong.id}" readonly>
  Tên phòng: <input type="text" name="tenPhong" value="${phong.tenPhong}"> <br>
  Giá mỗi đêm: <input type="text" name="giaMoiDem" value="${phong.giaMoiDem}"> <br>
  Con trong:
  Hoạt động: <input type="radio" name="conTrong" value="true" ${phong.conTrong == true ? "checked" : ""}>
  Không hoạt động: <input type="radio" name="conTrong" value="true" ${phong.conTrong == false ? "checked" : ""}>
  Ngày cập nhật: <input type="date" name="ngayCapNhat" value="${phong.ngayCapNhat}"> <br>
  Tên loại phòng:
  <select name="loaiPhongId">
    <c:forEach items="${listLoaiPhong}" var="lp">
      <option value="${lp.id}" label="${lp.tenLoai}" ${phong.loaiPhong.id == lp.id ? "selected" : ""}></option>
    </c:forEach>
  </select>
  <br>
  <button>Save</button>

</form>
</body>
</html>
