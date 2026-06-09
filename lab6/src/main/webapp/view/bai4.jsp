<%@ page pageEncoding="UTF-8"%>
<%@ taglib uri="http://sun.com" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lab 06 - Bài 4</title>
    <link rel="stylesheet" href="https://jsdelivr.net">
</head>
<body class="container mt-4">
    <h2 class="text-danger mb-4">Lab 06 - Bài 4: Native Query & Stored Procedure</h2>
    <div class="mb-4 p-3 bg-light border rounded">
        <a href="bai4?action=random" class="btn btn-danger">🎲 Lấy ngẫu nhiên 10 Video</a>
    </div>
    <c:if test="${not empty videos}">
        <table class="table table-bordered table-striped">
            <thead class="table-danger"><tr><th>Mã Video</th><th>Tiêu đề Video</th><th>Mô tả</th></tr></thead>
            <tbody>
                <c:forEach var="v" items="${videos}">
                    <tr><td>${v.id}</td><td>${v.title}</td><td>${v.description}</td></tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>
</body>
</html>
