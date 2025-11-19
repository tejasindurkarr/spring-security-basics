package com.tejas2.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestController2 {
	
	@GetMapping("/example1")
	public String Example() {
		
		return "Hellow Example !";	
	}
	
	@GetMapping("/example2")
	public String Example2() {
		
		return "Hellow Example 2 !";
	}
	
	@GetMapping("/admin")
	public String Example21() {
		
		return "Am User !";
	}

	@GetMapping("/user1")
	public String Example3() {
		
		return "Hellow User 1";
	}
	
	@GetMapping("/user2")
	public String Example4() {
		
		return "Hellow User 2";
	}
	
	@GetMapping("/user3")
	public String Example5() {
		
		return "Hellow user 3";
	}
}
