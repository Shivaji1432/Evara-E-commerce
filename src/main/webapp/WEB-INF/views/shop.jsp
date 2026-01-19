<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">

<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />

<!--=============== FLATICON ===============-->
<link rel="stylesheet"
	href="https://cdn-uicons.flaticon.com/2.0.0/uicons-regular-straight/css/uicons-regular-straight.css" />

<!--=============== SWIPER CSS ===============-->
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/swiper@11/swiper-bundle.min.css" />

<!--=============== CSS ===============-->
<link rel="stylesheet" href="./assets/css/styles.css" />

<title>Ecommerce Website</title>
</head>

<body>
	<!--=============== HEADER ===============-->
	<jsp:include page="header.jsp"></jsp:include>
	<!--=============== MAIN ===============-->
	<main class="main">
		<!--=============== BREADCRUMB ===============-->
		<section class="breadcrumb">
			<ul class="breadcrumb__list flex container">
				<li><a href="index.jsp" class="breadcrumb__link">Home</a></li>
				<li><span class="breadcrumb__link"></span>></li>
				<li><span class="breadcrumb__link">Shop</span></li>
			</ul>
		</section>

		<!--=============== PRODUCTS ===============-->
		<section class="products container section--lg">
			<!-- TOTAL COUNT -->
			<p class="total__products">
				We found <span>${totalProducts}</span> items for you!
			</p>
			<div class="products__container grid">
				<c:forEach var="dt" items="${products}">
					<div class="product__item">
						<div class="product__banner">
							<a href="details?pid=${dt.id}" class="product__images"> <img
								src="product_img/${dt.image}" alt="${dt.name}"
								class="product__img default" /> <img
								src="product_img/${dt.image}" alt="${dt.name}"
								class="product__img hover" />
							</a>
							<div class="product__actions">
								<a href="#" class="action__btn" aria-label="Quick View"> <i
									class="fi fi-rs-eye"></i>
								</a> <a href="addwishlist?pid=${dt.id }" class="action__btn"
									aria-label="Add to Wishlist"> <i class="fi fi-rs-heart"></i>
								</a> <a href="#" class="action__btn" aria-label="Compare"> <i
									class="fi fi-rs-shuffle"></i>
								</a>
							</div>
							<div class="product__badge light-pink">Hot</div>
						</div>

						<div class="product__content">
							<span class="product__category">${dt.category.name}</span> <a
								href="details?pid=${dt.id}">
								<h3 class="product__title">${dt.name}</h3>
							</a>
							<div class="product__rating">
								<i class="fi fi-rs-star"></i> <i class="fi fi-rs-star"></i> <i
									class="fi fi-rs-star"></i> <i class="fi fi-rs-star"></i> <i
									class="fi fi-rs-star"></i>
							</div>
							<div class="product__price flex">
								<span class="new__price">Rs.${dt.price}</span>
							</div>
							<a href="addcart?pid=${dt.id}" class="action__btn cart__btn"
								aria-label="Add To Cart"> <i
								class="fi fi-rs-shopping-bag-add"></i>
							</a>
						</div>
					</div>
				</c:forEach>

			</div>
			<ul class="pagination">
				<c:if test="${currentPage > 1}">
					<li><a href="shop?cid=${cid}&page=${currentPage-1}"
						class="pagination__link">Prev</a></li>
				</c:if>

				<c:forEach var="i" begin="1" end="${totalPages}">
					<li><a href="shop?cid=${cid}&page=${i}"
						class="pagination__link ${i == currentPage ? 'active' : ''}">${i}</a>
					</li>
				</c:forEach>

				<c:if test="${currentPage < totalPages}">
					<li><a href="shop?cid=${cid}&page=${currentPage+1}"
						class="pagination__link">Next</a></li>
				</c:if>
			</ul>

		</section>

		<!--=============== NEWSLETTER ===============-->
		<section class="newsletter section">
			<div class="newsletter__container container grid">
				<h3 class="newsletter__title flex">
					<img src="./assets/img/icon-email.svg" alt=""
						class="newsletter__icon" /> Sign in to Newsletter
				</h3>
				<p class="newsletter__description">...and receive $25 coupon for
					first shopping.</p>
				<form action="" class="newsletter__form">
					<input type="text" placeholder="Enter Your Email"
						class="newsletter__input" />
					<button type="submit" class="newsletter__btn">Subscribe</button>
				</form>
			</div>
		</section>
	</main>

	<!--=============== FOOTER ===============-->
	<footer class="footer container">
		<div class="footer__container grid">
			<div class="footer__content">
				<a href="index.jsp" class="footer__logo"> <img
					src="./assets/img/logo.svg" alt="" class="footer__logo-img" />
				</a>
				<h4 class="footer__subtitle">Contact</h4>
				<p class="footer__description">
					<span>Address:</span> 13 Tlemcen Road, Street 32, Beb-Wahren
				</p>
				<p class="footer__description">
					<span>Phone:</span> +01 2222 365 /(+91) 01 2345 6789
				</p>
				<p class="footer__description">
					<span>Hours:</span> 10:00 - 18:00, Mon - Sat
				</p>
				<div class="footer__social">
					<h4 class="footer__subtitle">Follow Me</h4>
					<div class="footer__links flex">
						<a href="#"> <img src="./assets/img/icon-facebook.svg" alt=""
							class="footer__social-icon" />
						</a> <a href="#"> <img src="./assets/img/icon-twitter.svg" alt=""
							class="footer__social-icon" />
						</a> <a href="#"> <img src="./assets/img/icon-instagram.svg"
							alt="" class="footer__social-icon" />
						</a> <a href="#"> <img src="./assets/img/icon-pinterest.svg"
							alt="" class="footer__social-icon" />
						</a> <a href="#"> <img src="./assets/img/icon-youtube.svg" alt=""
							class="footer__social-icon" />
						</a>
					</div>
				</div>
			</div>
			<div class="footer__content">
				<h3 class="footer__title">Address</h3>
				<ul class="footer__links">
					<li><a href="#" class="footer__link">About Us</a></li>
					<li><a href="#" class="footer__link">Delivery Information</a></li>
					<li><a href="#" class="footer__link">Privacy Policy</a></li>
					<li><a href="#" class="footer__link">Terms & Conditions</a></li>
					<li><a href="#" class="footer__link">Contact Us</a></li>
					<li><a href="#" class="footer__link">Support Center</a></li>
				</ul>
			</div>
			<div class="footer__content">
				<h3 class="footer__title">My Account</h3>
				<ul class="footer__links">
					<li><a href="#" class="footer__link">Sign In</a></li>
					<li><a href="#" class="footer__link">View Cart</a></li>
					<li><a href="#" class="footer__link">My Wishlist</a></li>
					<li><a href="#" class="footer__link">Track My Order</a></li>
					<li><a href="#" class="footer__link">Help</a></li>
					<li><a href="#" class="footer__link">Order</a></li>
				</ul>
			</div>
			<div class="footer__content">
				<h3 class="footer__title">Secured Payed Gateways</h3>
				<img src="./assets/img/payment-method.png" alt=""
					class="payment__img" />
			</div>
		</div>
		<div class="footer__bottom">
			<p class="copyright">&copy; 2024 Evara. All right reserved</p>
			<span class="designer">Designer by Crypticalcoder</span>
		</div>
	</footer>

	<!--=============== SWIPER JS ===============-->
	<script
		src="https://cdn.jsdelivr.net/npm/swiper@11/swiper-bundle.min.js"></script>

	<!--=============== MAIN JS ===============-->
	<script src="assets/js/main.js"></script>
</body>

</html>