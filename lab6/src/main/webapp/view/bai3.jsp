<%@ page pageEncoding="UTF-8"%>
<%@ taglib uri="http://sun.com" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lab 06 - Bài 3</title>
    <link rel="stylesheet" href="https://jsdelivr.net">
</head>
<body class="container mt-4">
    <h2 class="text-success mb-4">Lab 06 - Bài 3: Sử dụng NamedQuery</h2>
    <div class="row g-3 bg-light p-3 border rounded mb-4">
        <form action="bai3" method="get" class="col-md-4">
            <input type="hidden" name="action" value="keyword">
            <label class="form-label fw-bold">Tìm theo từ khóa:</label>
            <div class="input-group">
                <input type="text" name="keyword" class="form-control" placeholder="Nhập tiêu đề...">
                <button class="btn btn-primary" type="submit">Tìm</button>
            </div>
        </form>
    </div>
    <c:if test="${not empty videos}">
        <table class="table table-bordered table-hover">
            <thead class="table-success"><tr><th>Mã Video</th><th>Tiêu đề</th><th>Lượt xem</th></tr></thead>
            <tbody>
                <c:forEach var="v" items="${videos}">
                    <tr><td>${v.id}</td><td>${v.title}</td><td>${v.views}</td></tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>
</body>
</html>
