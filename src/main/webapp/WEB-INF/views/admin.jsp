<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta http-equiv="X-UA-Compatible" content="IE=edge" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<link rel="shortcut icon" href="assets/images/favicon.svg"
	type="image/x-icon" />
<title>Sign In | PlainAdmin Demo</title>

<!-- ========== All CSS files linkup ========= -->
<link rel="stylesheet" href="assets/css/bootstrap.min.css" />
<link rel="stylesheet" href="assets/css/lineicons.css" />
<link rel="stylesheet" href="assets/css/materialdesignicons.min.css" />
<link rel="stylesheet" href="assets/css/fullcalendar.css" />
<link rel="stylesheet" href="assets/css/main.css" />

<style>
  body {
    background-color: #f4f7fc; /* theme background */
  }
  .login-card {
    max-width: 420px;
    margin: auto;
    border-radius: 12px;
    box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
    background: #fff;
  }
  .login-card h4 {
    font-weight: 600;
  }
  .btn-primary, .main-btn.primary-btn {
    background-color: #2563eb; /* blue */
    border: none;
  }
  .btn-primary:hover, .main-btn.primary-btn:hover {
    background-color: #1d4ed8;
  }
</style>
</head>
<body>

	<!-- ======== main-wrapper start =========== -->
	<main class="d-flex align-items-center justify-content-center vh-100">
		<!-- ========== signin-section start ========== -->
		<section class="signin-section w-100">
			<div class="login-card p-4">
				<h4 class="text-center mb-4">Sign In Form</h4>

				<form action="admin" method="post">
					<div class="mb-3">
						<label>Name</label>
						<input type="name" class="form-control" name="uname" placeholder="Enter UserName" />
					</div>
					<div class="mb-3">
						<label>Email</label>
						<input type="email" class="form-control" name="email" placeholder="Enter Email" />
					</div>
					<div class="mb-3">
						<label>Phone</label>
						<input type="phone" class="form-control" name="phone" placeholder="Enter phone" />
					</div>

					<div class="mb-3">
						<label>Password</label>
						<input type="password" class="form-control" name="pass" placeholder="Enter Password"  />
					</div>

					<div class="d-flex justify-content-between align-items-center mb-3">
						<div class="form-check">
							<input class="form-check-input" type="checkbox" id="rememberMe" />
							<label class="form-check-label" for="rememberMe">
								Remember me next time
							</label>
						</div>
						<a href="reset-password.jsp" class="text-decoration-none">Forgot Password?</a>
					</div>

					<button type="submit" class="btn btn-primary w-100">Sign In</button>
				</form>
			</div>
		</section>
		<!-- ========== signin-section end ========== -->
	</main>
	<!-- ======== main-wrapper end =========== -->

	<!-- ========= All Javascript files linkup ======== -->
	<script src="assets/js/bootstrap.bundle.min.js"></script>
	<script src="assets/js/Chart.min.js"></script>
	<script src="assets/js/dynamic-pie-chart.js"></script>
	<script src="assets/js/moment.min.js"></script>
	<script src="assets/js/fullcalendar.js"></script>
	<script src="assets/js/jvectormap.min.js"></script>
	<script src="assets/js/world-merc.js"></script>
	<script src="assets/js/polyfill.js"></script>
	<script src="assets/js/main1.js"></script>
</body>
</html>
