package tech.hub.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.hub.model.MaterialModel;
import tech.hub.repository.StudyMaterialRepo;

@Service("materialService")
public class StudyMaterialService {

	@Autowired
	StudyMaterialRepo studymaterilRepo;
	
	public boolean isSave(MaterialModel model)
	{
		return studymaterilRepo.isSave(model);
		
	}
	
	public List<MaterialModel> getAllMaterials()
	{
		return studymaterilRepo.getAllMaterials();
	}
}
