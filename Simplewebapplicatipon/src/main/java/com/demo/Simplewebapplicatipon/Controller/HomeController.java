package com.demo.Simplewebapplicatipon.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller
@RestController
public class HomeController {
	
	@RequestMapping("/")
	//@ResponseBody
	public String greet() {
		System.out.print("I am here");
		return "welcome to page";
	}
	@RequestMapping("/about")
	public String About() {
		return "This is about page";
	}
}
