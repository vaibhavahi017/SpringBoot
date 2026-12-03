package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/Login")
public class EmployeeRegistration {
	
	@RequestMapping("/register")
	public ModelAndView registration() {
		ModelAndView view = new ModelAndView();
		view.setViewName("register");
		return view;
	}
	
	@RequestMapping(path = "/data",method = RequestMethod.POST)
	public String getData(@RequestParam String email,@RequestParam String username,@RequestParam String password, Model model) { //how to take the req from jsp page internally call hhtpservletrequest
	//String mail =	req.getParameter("email");//same name are used in jsp file
	//String uname =	req.getParameter("username");
	//String password =	req.getParameter("password");
	
	
	//how to set the value
	model.addAttribute("mail", email);
	model.addAttribute("username", username);
	model.addAttribute("password", password);
		return "result";
	}
}
