package tech.hub.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import tech.hub.model.CourseModel;
import tech.hub.model.StudentModel;
import tech.hub.service.CourseService;
import tech.hub.service.StudentService;

@Controller
@RequestMapping("student")
public class StudentController {

	@Autowired
	StudentService studService;
	
	@Autowired
	CourseService courseService;

	@GetMapping("/save")
	public String openStudentForm(Map<String, Object> map) {

	    List<CourseModel> list = courseService.getAllCourses();
	    map.put("courseList", list);

	    return "addstudent";
	}
	@PostMapping("/save")
	public String saveStudent(StudentModel model, Map<String, Object> map) {

	    boolean result = studService.isAddStudent(model);

	    List<CourseModel> list = courseService.getAllCourses();
	    map.put("courseList", list);

	    if (result) {
	        map.put("msg", "Student added successfully");
	    } else {
	        map.put("msg", "Student not added successfully");
	    }

	    return "addstudent";
	}
}
