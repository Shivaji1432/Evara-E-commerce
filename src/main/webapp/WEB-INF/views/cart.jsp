<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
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
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script src="https://checkout.razorpay.com/v1/checkout.js"></script>
<script type="text/javascript">
const payment = (total) => {
    $.get('payment', {total}, function(rt) {
        const ord = JSON.parse(rt);

        var options = {
            "key": "rzp_test_RM7lvIH4zp2WKQ", // Test key
            "amount": ord.amount, // in paise
            "currency": "INR",
            "name": "Acme Corp",
            "description": "Test Transaction",
            "image": "https://example.com/your_logo",
            "order_id": ord.id, // Razorpay order ID from backend
            "handler": function(response) {
               /*  alert(response.razorpay_payment_id);
                alert(response.razorpay_order_id);
                alert(response.razorpay_signature); */
                $.get("makeorder",{payid:response.razorpay_payment_id},function(rt){
		        	alert(rt)
		        	location.reload()
                })
            },
            "prefill": {
                "name": "Gaurav Kumar",
                "email": "gaurav.kumar@example.com",
                "contact": "+919876543210"
            },
            "notes": {
                "address": "Razorpay Corporate Office"
            },
            "theme": {
                "color": "#3399cc"
            },
            // Explicitly enable payment methods
            "method": {
                "upi": true,
                "card": true,
                "netbanking": true,
                "wallet": true
            }
        };

        var rzp1 = new Razorpay(options);
        rzp1.on('payment.failed', function(response) {
            alert(response.error.code);
            alert(response.error.description);
            alert(response.error.source);
            alert(response.error.step);
            alert(response.error.reason);
            alert(response.error.metadata.order_id);
            alert(response.error.metadata.payment_id);
        });

        rzp1.open();
    });
}
</script>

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
				<li><span class="breadcrumb__link"></span>></li>
				<li><span class="breadcrumb__link">Cart</span></li>
			</ul>
		</section>

		<!--=============== CART ===============-->
		<section class="cart section--lg container">
			<div class="table__container">
				<form action="update" method="post">
					<table class="table">
						<thead>
							<tr>
								<th>Image</th>
								<th>Name</th>
								<th>Price</th>
								<th>Quantity</th>
								<th>Subtotal</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="dt" items="${carts}">
								<tr>
									<!-- Product Image -->
									<td><img src="product_img/${dt.product.image}"
										alt="${dt.product.name}" class="table__img" /></td>

									<!-- Product Name & Description -->
									<td>
										<h3 class="table__title">${dt.product.name}</h3>
										<p class="table__description">${dt.product.description}</p>
									</td>

									<!-- Product Price -->
									<td><span class="table__price">Rs.${dt.product.price}</span></td>

									<!-- Quantity Input -->
									<td><input type="hidden" name="cid" value="${dt.id}" /> <input
										type="number" name="qty" value="${dt.qty}" class="quantity"
										min="1" /></td>

									<!-- Subtotal -->
									<td><span class="subtotal">Rs.${dt.qty * dt.product.price}</span></td>

									<!-- Delete Button -->
									<td><i class="fi fi-rs-trash table__trash"
										style="cursor: pointer;" onclick="deleteCart(${dt.id})"></i></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>

					<!-- Cart Actions INSIDE the form -->
					<div class="cart__actions">
						<button type="submit" class="btn flex btn__md">
							<i class="fi-rs-shuffle"></i> Update Cart
						</button>
						<a href="shop" class="btn flex btn__md"> <i
							class="fi-rs-shopping-bag"></i> Continue Shopping
						</a>
					</div>
				</form>
			</div>

			<div class="divider">
				<i class="fi fi-rs-fingerprint"></i>
			</div>

			<div class="cart__group grid">
				<div>
					<div class="cart__shippinp">
						<h3 class="section__title">Calculate Shipping</h3>
						<form action="" class="form grid">
							<input type="text" class="form__input"
								placeholder="State / Country" />
							<div class="form__group grid">
								<input type="text" class="form__input" placeholder="City" /> <input
									type="text" class="form__input" placeholder="PostCode" />
							</div>
							<div class="form__btn">
								<button class="btn flex btn--sm">
									<i class="fi-rs-shuffle"></i> Update
								</button>
							</div>
						</form>
					</div>
					<div class="cart__coupon">
						<h3 class="section__title">Apply Coupon</h3>
						<form action="" class="coupon__form form grid">
							<div class="form__group grid">
								<input type="text" class="form__input"
									placeholder="Enter Your Coupon" />
								<div class="form__btn">
									<button class="btn flex btn--sm">
										<i class="fi-rs-label"></i> Aplly
									</button>
								</div>
							</div>
						</form>
					</div>
				</div>

				<c:set var="subtotal" value="0" />
				<c:forEach var="dt" items="${carts}">
					<c:set var="subtotal"
						value="${subtotal + (dt.qty * dt.product.price)}" />
				</c:forEach>

				<c:set var="shipping" value="0" />
				<c:set var="total" value="${subtotal + shipping}" />

				<div class="cart__total">
					<h3 class="section__title">Cart Totals</h3>
					<table class="cart__total-table">
						<tr>
							<td><span class="cart__total-title">Cart Subtotal</span></td>
							<td><span class="cart__total-price">Rs.${subtotal}</span></td>
						</tr>
						<tr>
							<td><span class="cart__total-title">Shipping</span></td>
							<td><span class="cart__total-price">Rs.${shipping}</span></td>
						</tr>
						<tr>
							<td><span class="cart__total-title">Total</span></td>
							<td><span class="cart__total-price">Rs.${total}</span></td>
						</tr>
					</table>

					<!-- Pay Button -->
					<button class="btn flex btn--md"s
						onclick="payment(${total})">Pay</button>
				</div>

			</div>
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