package tech.hub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.hub.model.StudentModel;
import tech.hub.repository.StudentRepo;

@Service
public class StudentService {

	@Autowired
	StudentRepo studentRepo;
	
	public boolean isAddStudent(StudentModel model)
	{
		return studentRepo.isAddStudent(model);
	}
}
