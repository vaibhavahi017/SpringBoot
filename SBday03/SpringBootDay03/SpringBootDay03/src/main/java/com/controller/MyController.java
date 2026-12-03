package com.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	
	@RequestMapping("/myurl")
	public String GetWishMessage() {
		return "Hello Man this is SpringBoot";
	}

}
