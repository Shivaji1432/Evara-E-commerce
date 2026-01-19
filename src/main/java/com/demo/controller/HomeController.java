package com.demo.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.CloseableThreadContext.Instance;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.demo.model.Cart;
import com.demo.model.Category;
import com.demo.model.Order;
import com.demo.model.OrderDetails;
import com.demo.model.Product;
import com.demo.model.Role;
import com.demo.model.User;
import com.demo.model.Wishlist;
import com.demo.service.CartService;
import com.demo.service.CategoryService;
import com.demo.service.OrderDetailsService;
import com.demo.service.OrderService;
import com.demo.service.ProductService;
import com.demo.service.RoleService;
import com.demo.service.UserService;
import com.demo.service.WishlistService;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	User user;
	@Autowired
	CategoryService categoryService;

	@Autowired
	CartService cartService;

	@Autowired
	ProductService productService;

	@Autowired
	UserService userService;

	@Autowired
	RoleService roleService;
	
	@Autowired
	OrderService orderService;
	
	@Autowired
	OrderDetailsService detailsService;

	@Autowired
	WishlistService wishlistService;
	
	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("categories", categoryService.getAllCategories());
		model.addAttribute("products", productService.getAllProducts());
		return "index";
	}

	@GetMapping("/accounts")
	public String accounts(Model model) {
		User u = userService.getUserById(user.getId());
		List<Order> ord = orderService.orderByUser(u);
		model.addAttribute("orders", ord);
		return "accounts";

	}

//***************************************************************************************//
	@GetMapping("/cart")
	public String cart(Model model, HttpSession session) {
	    User user = (User) session.getAttribute("userLoggedIn");
	    if (user == null || !"USER".equalsIgnoreCase(user.getRoles().getRoleName()))
	        return "redirect:/loginRegister";

	    List<Cart> carts = cartService.cartByUser(user);
	    model.addAttribute("carts", carts);
	    return "cart";
	}


	@GetMapping("/addcart")
	public String addCart(@RequestParam("pid") int id, HttpSession session) {
		 User user = (User) session.getAttribute("userLoggedIn");
		    if (user == null || !"USER".equalsIgnoreCase(user.getRoles().getRoleName())) {
		        return "redirect:/loginRegister";
		    }


		User u = userService.getUserById(user.getId());
		Product p = productService.getProductById(id);

		Cart cart = new Cart();
		cart.setUser(u);
		cart.setProduct(p);
		cart.setQty(1); // default quantity 1

		cartService.addorUpdateCart(cart);

		return "redirect:/";
	}

	@PostMapping("/update")
	public String updateCart(@RequestParam("cid") List<Integer> cids, @RequestParam("qty") List<Integer> qtys,
			RedirectAttributes redirectAttributes) {

		for (int i = 0; i < cids.size(); i++) {
			Cart cart = cartService.cartById(cids.get(i));
			cartService.updateCartQty(cart, qtys.get(i)); // replace quantity
		}

		redirectAttributes.addFlashAttribute("msg", "Cart updated successfully!");
		return "redirect:/cart";
	}

	@GetMapping("/payment")
	public void makePayment(@RequestParam("total") double total,HttpServletResponse resp, HttpSession session) {
		
		

		try {
			PrintWriter pw=resp.getWriter();
			RazorpayClient razorpay = new RazorpayClient("rzp_test_RM7lvIH4zp2WKQ", "6nPqNRhRJRBaovtMwBytSSjK");

			JSONObject orderRequest = new JSONObject();
			orderRequest.put("amount",total*100); 
			orderRequest.put("currency","INR");
			orderRequest.put("receipt", "receipt#1");
			JSONObject notes = new JSONObject();
			notes.put("notes_key_1","Tea, Earl Grey, Hot");
			orderRequest.put("notes",notes);

			com.razorpay.Order order = razorpay.orders.create(orderRequest);
			
			pw.append(order.toString());
		} catch (RazorpayException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	@GetMapping("/makeorder")
	public void makeOrder(HttpServletResponse resp,HttpServletRequest req ,HttpSession session ) throws IOException {
		PrintWriter pw=resp.getWriter();
		 User user = (User) session.getAttribute("userLoggedIn");
		    if (user == null || !"USER".equalsIgnoreCase(user.getRoles().getRoleName())) {
		       pw.append("User Not LoggedIn");
		    }

		String payid=req.getParameter("payid");
		User u=userService.getUserById(user.getId());
		Order ord=new Order();
		ord.setPayid(payid);
		ord.setDate(new Date());
		ord.setPaymentType("online");
		ord.setStatus("pending");
		ord.setUser(u);
		
		Order createOrder=orderService.addorUpdateOrder(ord);
		
		List<Cart> carts=cartService.cartByUser(u);
		for (Cart c : carts) {
			OrderDetails details=new OrderDetails();
			details.setOrder(createOrder);
			details.setProduct(c.getProduct());
			details.setPrice(c.getProduct().getPrice());
			details.setQty(c.getQty());
			
			detailsService.addOrUpdate(details);
			
			Product pc=c.getProduct();
			pc.setStock(c.getProduct().getStock()-c.getQty());
			productService.addOrUpdateProduct(pc);
			cartService.delteCart(c.getId());
			
			
		}
		pw.append("order confirmed !!");
		
	}

//***************************************************************************************//

	@GetMapping("/details")
	public String details(Model model, @RequestParam("pid") int pid) {
		model.addAttribute("products", productService.getProductById(pid));
		return "details";
	}

	@GetMapping("/loginRegister")
	public String loginRegister(Model model) {
		/*
		 * model.addAttribute("user",new User()); only required when using spring form
		 */
		return "loginRegister";
	}

	@PostMapping("/login")
	public String loginUser(@RequestParam("email") String email, @RequestParam("pass") String pass, HttpSession session,
	        Model model) {
	    User user = userService.findByEmailAndPassword(email, pass);
	    if (user != null) {
	        session.setAttribute("userLoggedIn", user);
	        String roleName = user.getRoles().getRoleName();
	        if ("ADMIN".equalsIgnoreCase(roleName)) {
	            return "redirect:/admin/dashboard";
	        } else {
	            return "redirect:/"; // user home
	        }
	    } else {
	        model.addAttribute("error", "Invalid email or password");
	        return "loginRegister";
	    }
	}


	@GetMapping("/logout")
	public String userLogout(HttpSession session) {
		session.invalidate();
		return "loginRegister";
	}

	@PostMapping("/adduser")
	public String addUsers(@RequestParam("uname") String uname,
	                       @RequestParam("email") String email,
	                       @RequestParam("phone") String phone,
	                       @RequestParam("pass") String pass,
	                       @RequestParam(value="role", defaultValue="USER") String roleName, // default USER
	                       Model model) {

	    // Fetch Role from DB
	    Role role = roleService.getRoleByName(roleName);
	    if (role == null) {
	        model.addAttribute("error", "Invalid role selected!");
	        return "loginRegister";
	    }

	    User user = new User();
	    user.setName(uname);
	    user.setEmail(email);
	    user.setPhone(phone);
	    user.setPassword(pass);
	    user.setRoles(role);

	    userService.addOrUpdateUser(user);
	    model.addAttribute("msg", "Registered Successfully with role: " + role.getRoleName());

	    return "loginRegister";
	}



	/*********************** user end **************************/

	/*********************** Shop Start **************************/
	@GetMapping("/shop")
	public String shop(
	        @RequestParam(value = "cid", defaultValue = "0") int cid,
	        @RequestParam(value = "page", defaultValue = "1") int page,
	        @RequestParam(value = "size", defaultValue = "6") int size,
	        Model model) {

		size=8;
	    Page<Product> productPage;

	    if (cid > 0) {
	        productPage = productService.getProductsByCategoryPaginated(cid, page, size);
	    } else {
	        productPage = productService.getAllProductsPaginated(page, size);
	    }

	    model.addAttribute("products", productPage.getContent());
	    model.addAttribute("currentPage", page);
	    model.addAttribute("totalPages", productPage.getTotalPages());

	    // IMPORTANT COUNTS
	    model.addAttribute("totalProducts", productPage.getTotalElements());
	    model.addAttribute("cid", cid);

	    return "shop"; // or shop.jsp
	}


	/*********************** user end **************************/
	@GetMapping("/wishlist")
	public String wishlist(Model model, HttpSession session) {
	    User user = (User) session.getAttribute("userLoggedIn");
	    if (user == null || !"USER".equalsIgnoreCase(user.getRoles().getRoleName())) {
	        return "redirect:/loginRegister";
	    }

	    List<Wishlist> wishlists = wishlistService.getUserWishlist(user);
	    model.addAttribute("wishlist", wishlists);
	    return "wishlist";
	}

	@GetMapping("/addwishlist")
	public String addWishlist(@RequestParam("pid") int id, HttpSession session) {
		 User user = (User) session.getAttribute("userLoggedIn");
		    if (user == null || !"USER".equalsIgnoreCase(user.getRoles().getRoleName())) {
		        return "redirect:/loginRegister";
		    }


	    User u = userService.getUserById(user.getId());
	    Product p = productService.getProductById(id);

	    Wishlist wishlist = new Wishlist();
	    wishlist.setUser(u);
	    wishlist.setProduct(p);

	    wishlistService.addToWishlist(wishlist);

	    return "redirect:/wishlist";
	}

	@GetMapping("/removewishlist")
	public String removeWishlist(@RequestParam("pid") int pid, HttpSession session) {
		 User user = (User) session.getAttribute("userLoggedIn");
		    if (user == null || !"USER".equalsIgnoreCase(user.getRoles().getRoleName())) {
		        return "redirect:/loginRegister";
		    }

	    wishlistService.removeFromWishlist(pid);
	    return "redirect:/wishlist";
	}

}
