package com.demo.controller;

import com.demo.model.Category;
import com.demo.model.Product;
import com.demo.model.User;

import com.demo.service.CategoryService;
import com.demo.service.ProductService;
import com.demo.service.UserService;

import jakarta.servlet.http.HttpServletRequest;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class AdminController {

	@Autowired
	UserService userService;
	@Autowired
	ProductService productService;
	@Autowired
	CategoryService categoryService;

	@GetMapping("/admin")
	public String admin() {
		return "admin";
	}

	// ....................User Work Start...............................//
	
	@GetMapping("/users")
	public String users(Model model) {
		model.addAttribute("users",userService.getAllUser());
		return "users";
	}

	
	// ....................User Work End...............................//

	@GetMapping("/dashboard")
	public String dashboard() {
		return "dashboard";
	}

	@GetMapping("/orders")
	public String orders() {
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
