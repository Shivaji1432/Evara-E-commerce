<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<!-- ===== CSS ===== -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/bootstrap.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/lineicons.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/materialdesignicons.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/main.css">

<!-- Bootstrap Icons -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css"
	rel="stylesheet">
</head>

<body>

	<!-- ===== SIDEBAR ===== -->
	<aside class="sidebar-nav-wrapper">
		<!-- sidebar menu same as dashboard -->
		<div class="navbar-logo">
			<a href="${pageContext.request.contextPath}/admin/dashboard"> <img
				src="${pageContext.request.contextPath}/assets/images/logo/logo.svg"
				alt="logo" />
			</a>
			<c:if
				test="${sessionScope.userLoggedIn != null and sessionScope.userLoggedIn.roles.roleName eq 'ADMIN'}">
				<a href="${pageContext.request.contextPath}/">Go to Home Page</a>
			</c:if>
		</div>

		<nav class="sidebar-nav">
			<ul>
				<li class="nav-item ${pageTitle=='Dashboard'?'active':''}"><a
					href="${pageContext.request.contextPath}/admin/dashboard"> <span
						class="icon"><i class="bi bi-speedometer2"></i></span> <span
						class="text">Dashboard</span>
				</a></li>
				<li class="nav-item ${pageTitle=='Users'?'active':''}"><a
					href="${pageContext.request.contextPath}/admin/users"> <span
						class="icon"><i class="bi bi-people"></i></span> <span
						class="text">Users</span>
				</a></li>
				<li class="nav-item ${pageTitle=='Orders'?'active':''}"><a
					href="${pageContext.request.contextPath}/admin/orders"> <span
						class="icon"><i class="bi bi-bag-check"></i></span> <span
						class="text">Orders</span>
				</a></li>
				<li class="nav-item ${pageTitle=='Products'?'active':''}"><a
					href="${pageContext.request.contextPath}/admin/products"> <span
						class="icon"><i class="bi bi-box-seam"></i></span> <span
						class="text">Products</span>
				</a></li>
				<li class="nav-item ${pageTitle=='Categories'?'active':''}"><a
					href="${pageContext.request.contextPath}/admin/category"> <span
						class="icon"><i class="bi bi-tags"></i></span> <span class="text">Categories</span>
				</a></li>
			</ul>
		</nav>
	</aside>

	<div class="overlay"></div>

	<!-- ===== MAIN ===== -->
	<main class="main-wrapper">

		<!-- ===== HEADER ===== -->
		<header class="header">
			<div class="container-fluid">
				<div class="row">
					<div class="col-12">
						<div
							class="header-content d-flex justify-content-between align-items-center">
							<h4 class="mb-0">Admin Dashboard</h4>
						</div>
					</div>
				</div>
			</div>
		</header>

		<!-- ===== DASHBOARD ===== -->
		<section class="section">
			<div class="container-fluid">

				<!-- CARDS -->
				<div class="row g-4 mb-4">

					<div class="col-md-3">
						<div class="card-style">
							<h6>Total Users</h6>
							<h3>${totalUsers}</h3>
						</div>
					</div>

					<div class="col-md-3">
						<div class="card-style">
							<h6>Total Orders</h6>
							<h3>${totalOrders}</h3>
						</div>
					</div>

					<div class="col-md-3">
						<div class="card-style">
							<h6>Total Revenue</h6>
							<h3>₹ ${totalRevenue}</h3>
						</div>
					</div>

					<div class="col-md-3">
						<div class="card-style">
							<h6>Pending Orders</h6>
							<h3>${pendingOrders}</h3>
						</div>
					</div>

				</div>

				<!-- RECENT ORDERS -->
				<div class="card-style">
					<h5 class="mb-3">Recent Orders</h5>

					<table class="table">
						<thead>
							<tr>
								<th>ID</th>
								<th>Date</th>
								<th>Status</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="o" items="${recentOrders}">
								<tr>
									<td>${o.id}</td>
									<td>${o.date}</td>
									<td>${o.status}</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>

				</div>

			</div>
		</section>

	</main>

	<!-- ===== JS ===== -->
	<script
		src="${pageContext.request.contextPath}/assets/js/bootstrap.bundle.min.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/Chart.min.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/main1.js"></script>

</body>
</html>
