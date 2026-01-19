package com.demo.controller;

import com.demo.model.Category;
import com.demo.model.Order;
import com.demo.model.OrderDetails;
import com.demo.model.Product;
import com.demo.model.User;
import com.demo.service.CategoryService;
import com.demo.service.OrderService;
import com.demo.service.ProductService;
import com.demo.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	UserService userService;
	@Autowired
	OrderService orderService;
	@Autowired
	ProductService productService;
	@Autowired
	CategoryService categoryService;


	// ....................User Work Start...............................//
	
	@GetMapping("/users")
	public String users(Model model) {
		model.addAttribute("users",userService.getAllUser());
		return "users";
	}

	
	// ....................User Work End...............................//

	@GetMapping("/dashboard")
	public String dashboard(Model model,HttpSession session) {
		 // Get logged-in admin
	    User currentUser = (User) session.getAttribute("userLoggedIn");

	    if (currentUser == null || !"ADMIN".equalsIgnoreCase(currentUser.getRoles().getRoleName())) {
	        return "redirect:/loginRegister"; // not logged in or not admin
	    }

	    // ===== Dashboard Cards =====
	    int totalUsers = userService.getAllUser().size();        // Total Users
	    int totalOrders = orderService.allOrders().size();       // Total Orders
	    double totalRevenue = orderService.allOrders().stream() // Total Revenue
	                            .mapToDouble(o -> o.getOrderDetails()
	                                                      .stream()
	                                                      .mapToDouble(od -> od.getPrice() * od.getQty())
	                                                      .sum())
	                            .sum();
	    long pendingOrders = orderService.allOrders().stream()  // Pending Orders
	                            .filter(o -> "Pending".equals(o.getStatus()))
	                            .count();

	    model.addAttribute("totalUsers", totalUsers);
	    model.addAttribute("totalOrders", totalOrders);
	    model.addAttribute("totalRevenue", totalRevenue);
	    model.addAttribute("pendingOrders", pendingOrders);

	    // ===== Recent Orders =====
	    List<Order> recentOrders = orderService.allOrders().stream()
	                                .sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate()))
	                                .limit(5)
	                                .toList();
	    model.addAttribute("recentOrders", recentOrders);

	    // ===== Charts Data =====
	    // Example: Monthly Revenue (last 12 months)
	    String[] monthLabels = {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
	    double[] monthlyRevenue = new double[12];

	    List<Order> allOrders = orderService.allOrders(); // call once

	    for (int i = 0; i < 12; i++) {
	        int monthIndex = i + 1; // Jan = 1
	        double revenue = allOrders.stream()
	        	    .filter(o -> {
	        	        LocalDate localDate = o.getDate().toInstant()
	        	                               .atZone(ZoneId.systemDefault())
	        	                               .toLocalDate();
	        	        return localDate.getMonthValue() == monthIndex;
	        	    })
	        	    .mapToDouble(o -> o.getOrderDetails()
	        	                        .stream()
	        	                        .mapToDouble(od -> od.getPrice() * od.getQty())
	        	                        .sum())
	        	    .sum();
	        monthlyRevenue[i] = revenue;
	    }

	    model.addAttribute("monthLabels", monthLabels);
	    model.addAttribute("monthlyRevenue", monthlyRevenue);

	    // ===== Top Products by Quantity Sold =====
	    Map<Product, Integer> productQtyMap = new HashMap<>();
	    for (Order order : allOrders) {
	        for (OrderDetails od : order.getOrderDetails()) {
	            Product product = od.getProduct();
	            int qty = od.getQty();
	            productQtyMap.put(product, productQtyMap.getOrDefault(product, 0) + qty);
	        }
	    }

	    List<Map.Entry<Product, Integer>> topProducts = productQtyMap.entrySet().stream()
	            .sorted(Map.Entry.<Product, Integer>comparingByValue().reversed())
	            .limit(5) // top 5 products
	            .toList();

	    String[] topProductNames = topProducts.stream()
	            .map(e -> e.getKey().getName())
	            .toArray(String[]::new);

	    int[] topProductQty = topProducts.stream()
	            .mapToInt(Map.Entry::getValue)
	            .toArray();

	    model.addAttribute("topProductNames", topProductNames);
	    model.addAttribute("topProductQty", topProductQty);

	    return "dashboard"; // forwards to dashboard.jsp
	}


	@GetMapping("/orders")
	public String orders(Model model) {
		model.addAttribute("orders", orderService.allOrders());
		return "orders";
	}

	// ....................Category Work Start...............................//
	@GetMapping("/category")
	public String category(Model model) {
		List<Category> categories = categoryService.getAllCategories();
		model.addAttribute("categories", categories);
		return "category";
	}

	@PostMapping("/addcategory")
	public String addCategory(@RequestParam(value = "id", required = false) Integer id,
	                          @RequestParam("catname") String catname,
	                          @RequestParam("file") MultipartFile file,
	                          HttpServletRequest req) {

	    Category c;

	    if (id != null && id > 0) {	        
	        c = categoryService.getCategoryById(id);
	        if (c == null) {
	            c = new Category();
	        }
	    } else {
	        c = new Category();
	    }

	    c.setName(catname);

	    if (!file.isEmpty()) {
	        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
	        String path = req.getServletContext().getRealPath("/");
	        String mypath = path + File.separator + "category_img";

	        File createfile = new File(mypath);
	        if (!createfile.exists()) {
	            createfile.mkdir();
	        }

	        File savedFile = new File(createfile, fileName);

	        try {
	            file.transferTo(savedFile);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        c.setImage(fileName);
	    }

	    categoryService.addorUpdateCategory(c);

	    return "redirect:category";
	}

	@GetMapping("/delete")
	public String deleteCategory(@RequestParam("id")int id) {
		categoryService.deleteById(id);
		return "redirect:category";
	}
	@GetMapping("/edit")
	public String editCategory(@RequestParam("id") int id, Model model) {
	    model.addAttribute("category", categoryService.getCategoryById(id));
	    model.addAttribute("categories", categoryService.getAllCategories());
	    return "category"; // ✅ no redirect
	}


	// ....................Category Work End...............................//
	
	// ....................Product Work Start...............................//
	
	@GetMapping("/products")
	public String products(Model model) {
		List<Category> categories = categoryService.getAllCategories();
		List<Product> products = productService.getAllProducts();
		model.addAttribute("categories", categories);
		model.addAttribute("products", products);
		return "products";
	}

	@PostMapping("/addproduct")
	public String addProduct(@RequestParam(value = "id", required = false) Integer id,
	                         @RequestParam("pname") String pname,
	                         @RequestParam("desc") String desc,
	                         @RequestParam("price") double price,
	                         @RequestParam("stock") int stock,
	                         @RequestParam("category") Integer categoryId,
	                         @RequestParam("file") MultipartFile file,
	                         HttpServletRequest req) {

	    Product p;

	    if (id != null && id > 0) {
	        p = productService.getProductById(id);
	        if (p == null) {
	            p = new Product();
	        }
	    } else {
	        p = new Product();
	    }
	    p.setName(pname);
	    p.setDescription(desc);
	    p.setPrice(price);
	    p.setStock(stock);

	    if (categoryId != null) {
	        Category category = categoryService.getCategoryById(categoryId);
	        p.setCategory(category);
	    }
	    
	    if (!file.isEmpty()) {
	        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
	        String path = req.getServletContext().getRealPath("/");
	        String mypath = path + File.separator + "product_img";

	        File createfile = new File(mypath);
	        if (!createfile.exists()) {
	            createfile.mkdir();
	        }

	        File savedFile = new File(createfile, fileName);

	        try {
	            file.transferTo(savedFile);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        p.setImage(fileName);
	    }
	    
	    productService.addOrUpdateProduct(p);

	    return "redirect:products";
	}

	
	@GetMapping("/deleteproduct")
	public String deleteProduct(@RequestParam("id")int id) {
		productService.deleteProduct(id);
		return "redirect:products";
	}
	@GetMapping("/editproduct")
	public String editProduct(@RequestParam("id") int id, Model model) {
	    model.addAttribute("product", productService.getProductById(id));
	    model.addAttribute("products", productService.getAllProducts());
	    model.addAttribute("categories",categoryService.getAllCategories());
	    return "products"; 
	}
	// ....................Product Work End...............................//

}
