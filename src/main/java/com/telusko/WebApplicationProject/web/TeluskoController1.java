package com.telusko.WebApplicationProject.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class TeluskoController1 
{

	
	@RequestMapping("/welcome")
	public ModelAndView displaySomeInformation() 
	{
	
		ModelAndView mav = new ModelAndView();
		mav.addObject("message", "Hello! Welcome to our first App");
		mav.setViewName("index");
		
		return mav;
	}
}
