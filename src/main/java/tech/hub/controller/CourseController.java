package tech.hub.controller;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;

import tech.hub.model.CourseModel;
import tech.hub.service.CourseService;

@Controller
@RequestMapping("/course")
public class CourseController {

	@Autowired
	CourseService courseService;
	
	@PostMapping("/save")
	public String save(CourseModel model, Map<String ,String> map)
	{
		boolean result = courseService.isaddCourse(model);
		
		if(result)
		{
			map.put("msg","Course save successfully");
		}  
		else
		{
			map.put("msg", "course not save");
		}
//		System.out.println("controller called");   
		return "addcourse";  
	}
	
	@GetMapping("/viewcourse") 
	public String viewCourse(Map<String,List<CourseModel>> map)
	{
		List<CourseModel> list = courseService.getAllCourses();
		map.put("clist", list);
		return "viewcourse";
	}
	
	@GetMapping("/delcourse") 
	public RedirectView viewCourse(@RequestParam("cid") Integer cid)  
	{
		boolean result = courseService.isDelete(cid);
		RedirectView rv = new RedirectView();
		
		rv.setUrl("viewcourse");
		return rv;  
	}
	
	@GetMapping("/updcourse")
	public String updateCourse(@RequestParam("cid") Integer cid, @RequestParam("name") String name , Map<String , String> map)
	{
		map.put("cid",""+cid);
		map.put("course",""+name);
		return "updatecourse";   
	}
	
	@PostMapping("/finalupdate")
	public boolean finalUpdate(CourseModel model)
	{
		return courseService.isCourseUpdate(model);
		
	}
}
