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
    
    <div class="mb-4 p-3 bg-light border rounded d-flex gap-4 align-items-center">
        <div>
            <a href="bai4?action=random" class="btn btn-danger">🎲 Lấy ngẫu nhiên 10 Video</a>
        </div>

        <form action="bai4" method="get" class="d-flex align-items-center gap-2 m-0 flex-grow-1">
            <input type="hidden" name="action" value="byYear">
            <label class="fw-bold text-nowrap m-0">Thống kê theo năm:</label>
            <input type="number" name="year" class="form-control" style="width: 120px;" placeholder="2026" required>
            <button type="submit" class="btn btn-dark">Xem thống kê</button>
        </form>
    </div>

    <c:if test="${not empty videos}">
        <h4>🎲 Danh sách 10 Video ngẫu nhiên:</h4>
        <table class="table table-bordered table-striped">
            <thead class="table-danger"><tr><th>Mã Video</th><th>Tiêu đề Video</th><th>Mô tả</th></tr></thead>
            <tbody>
                <c:forEach var="v" items="${videos}">
                    <tr><td>${v.id}</td><td>${v.title}</td><td>${v.description}</td></tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>

    <c:if test="${not empty reports}">
        <h4>📊 Báo cáo thống kê lượt thích theo năm:</h4>
        <table class="table table-bordered table-striped">
            <thead class="table-dark"><tr><th>Tiêu đề Video</th><th>Tổng số lượt thích</th><th>Mới nhất</th><th>Cũ nhất</th></tr></thead>
            <tbody>
                <c:forEach var="r" items="${reports}">
                    <tr><td>${r.group}</td><td>${r.likes}</td><td>${r.newest}</td><td>${r.oldest}</td></tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>
</body>
</html>
