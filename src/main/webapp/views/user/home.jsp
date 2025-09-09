<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>User Home</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" />
</head>
<body class="container mt-4">
	<h2>Xin chào User!</h2>
	<h4>Danh sách tất cả Category</h4>

	<table class="table table-bordered text-center align-middle">
		<thead class="table-dark">
			<tr>
				<th>ID</th>
				<th>Tên Category</th>
				<th>Mô tả</th>
				<th>Ảnh</th>
				<th>Người tạo</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="c" items="${listcate}">
				<tr>
					<td>${c.id}</td>
					<td>${c.categoryname}</td>
					<td>${c.description}</td>
					<td><img
						src="${pageContext.request.contextPath}/image/${c.image}"
						width="100" height="80" class="img-thumbnail" /></td>
					<td>${c.user.username}</td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>
