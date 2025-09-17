package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.demo.model.User;
import com.demo.service.CategoryService;
import com.demo.service.ProductService;
import com.demo.service.UserService;

@Controller
public class HomeController {

	@Autowired
	CategoryService categoryService;
	@Autowired
	ProductService productService;
	
	@Autowired
	UserService userService;
	
	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("categories",categoryService.getAllCategories());
		model.addAttribute("products",productService.getAllProducts());
		return "index";
	}
	@GetMapping("/accounts")
	public String accounts(Model model) {
		return "accounts";
	}
	@GetMapping("/cart")
	public String cart(Model model) {
		return "cart";
	}
	@GetMapping("/checkout")
	public String checkout(Model model) {
		return "checkout";
	}
	@GetMapping("/compare")
	public String compare(Model model) {
		return "compare";
	}
	
	@GetMapping("/details")
	public String details(Model model , @RequestParam("pid")int pid) {
		model.addAttribute("products",productService.getProductById(pid));
		return "details";
	}
	@GetMapping("/loginRegister")
	public String loginRegister(Model model) {
		
		return "loginRegister";
	}
	@PostMapping("/adduser")
	public String addUsers(@RequestParam("uname")String uname,
			              @RequestParam("email")String email,
			              @RequestParam("phone")String phone,
			              @RequestParam("pass")String pass,Model model){
		User user=new User();
		user.setName(uname);
		user.setEmail(email);
		user.setPhone(phone);
		user.setPassword(pass);
		
		model.addAttribute("msg", "Register Successfully !!!");
		userService.addOrUpdateUser(user);
		
		return "loginRegister";
	}
	
	/***********************user end**************************/
	@GetMapping("/shop")
	public String shop(Model model) {
		return "shop";
	}
	@GetMapping("/wishlist")
	public String wishlist(Model model) {
		return "wishlist";
	}
	
}
