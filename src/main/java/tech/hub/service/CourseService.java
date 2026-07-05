package tech.hub.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.hub.model.CourseModel;
import tech.hub.repository.CourseRepo;



@Service("courseService")
public class CourseService {

	@Autowired
	CourseRepo courseRepo;
	
	public boolean isaddCourse(CourseModel model)
	{
		return courseRepo.isaddCourse(model);
		
	}
	
	public List<CourseModel> getAllCourses()
	{
		return courseRepo.getAllCourses();
	}
	
	public boolean isDelete(int courseId)
	{
		return courseRepo.isDelete(courseId);
	}
	
	public boolean isCourseUpdate(CourseModel model)
	{
		return courseRepo.isUpdateCourse(model);
	}
}
