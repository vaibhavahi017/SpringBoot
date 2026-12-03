package com.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class DynamicController {
	
	//For model used
	/*@RequestMapping("dynamic")
	public String dynamicData(Model model) {
		model.addAttribute("name", "Vaibhav");
		model.addAttribute("wicket", 5);
		
		List<String> famousName =Arrays.asList("virat","Rohit","SRK","allu arjun");
		model.addAttribute("famous", famousName);
		
		return "print";
	
	
	}		*/
 
	@RequestMapping("dynamic")
	public ModelAndView dynamicData() {
		  ModelAndView view = new ModelAndView();
		  view.addObject("name", "Vaibhav");
		  view.addObject("wicket", 10);
		  
			List<String> famousName =Arrays.asList("virat","Rohit","SRK","allu arjun");
			view.addObject("famous", famousName);
		    view.setViewName("print");//public ModelAndView dynamicData() without this it cannot work
		 // view.setViewName("prints");
		
		return view;

}
}
