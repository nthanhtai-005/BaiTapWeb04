<%@ page contentType="text/html;charset=UTF-8"%>
<html>
<head>
<title>Thêm Category</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" />
</head>
<body class="container mt-4">
	<h2>Thêm Category</h2>
	<form
		action="${pageContext.request.contextPath}/${sessionScope.user.roleid == 3 ? 'admin' : 'manager'}/category/save"
		method="post">
		<div class="mb-3">
			<label class="form-label">Tên Category</label> <input type="text"
				name="name" class="form-control" />
		</div>
		<div class="mb-3">
			<label class="form-label">Mô tả</label>
			<textarea name="description" class="form-control"></textarea>
		</div>
		<div class="mb-3">
			<label class="form-label">Ảnh</label> <input type="text" name="image"
				class="form-control" />
		</div>
		<button type="submit" class="btn btn-primary">Lưu</button>
		<a href="${pageContext.request.contextPath}/admin/home"
			class="btn btn-secondary">Hủy</a>
	</form>

</body>
</html>
