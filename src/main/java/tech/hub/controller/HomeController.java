package tech.hub.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import tech.hub.model.Login;

@Controller
public class HomeController {

	@RequestMapping(value="/",method=RequestMethod.GET)
	public String homePage()
	{
		return "home";
	}  
	
	@RequestMapping(value="/validate",method = RequestMethod.POST)
	public String validateUser(Login login,Map<String , String> map)  
	{
		if(login.getUserName().equals("admin") && login.getPassword().equals("admin"))   
		{
			map.put("user","admin");  
			return "admindashboard";    
		}                             
		else  
		{
			return "home";   
		}    
	}     
	@RequestMapping(value="/addnewcourse", method =RequestMethod.GET)
	public String addNewCourse()
	{
		return "addcourse";
	}
}  
