package tech.hub.controller;
import java.io.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Map;
import java.io.File;
import java.io.IOException;
import java.util.List;

import tech.hub.model.CourseModel;
import tech.hub.model.MaterialModel;
import tech.hub.service.CourseService;
import tech.hub.service.StudyMaterialService;

@Controller
@RequestMapping("/upload")
public class UploadController {

	
	@Autowired
	CourseService courseService;
	
	@Autowired
	StudyMaterialService materialService;
	
	@RequestMapping("/material")
	public String uploadMaterial(Map<String,List<CourseModel>> map)
	{
		List<CourseModel> list = courseService.getAllCourses();
		map.put("clist", list);
		return "uploadmaterial"; 
	}
	
	@RequestMapping(value = "/savematerial", method = RequestMethod.POST)
	public String saveMaterial(@ModelAttribute MaterialModel model,
	                           HttpServletRequest request,Map<String,String> map) {

	    System.out.println("Upload Controller Called");

	    String topicName = model.getName();
	    MultipartFile fileData = model.getMaterial();

	    try {

	        // Get project deployment path
	        String projectPath = request.getServletContext().getRealPath("/");

	        // Create studymaterial folder
	        File folder = new File(projectPath + File.separator + "studymaterial");

	        if (!folder.exists()) {
	            folder.mkdirs();
	        }

	        // Complete file path
	        String filePath = folder.getAbsolutePath()
	                + File.separator
	                + fileData.getOriginalFilename();

	        System.out.println("Topic Name : " + topicName);
	        //System.out.println("Course Id  : " + cid);
	        System.out.println("Project Path : " + projectPath);
	        System.out.println("Folder Path  : " + folder.getAbsolutePath());
	        System.out.println("File Path    : " + filePath);

	        // Save file
	        fileData.transferTo(new File(filePath));

	        System.out.println("File Uploaded Successfully");
	        
	        boolean b = materialService.isSave(model);
	        
	        if(b)
	        {
	        	map.put("msg","File uploaded succesfully");
	        }
	        else      
	        {
	        	map.put("msg", "File Not uploaded successfully");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return "uploadmaterial";
	}
	
	@RequestMapping("/viewmaterial")
	public String viewMaterial(Map<String, Object> map)
	{
	    List<MaterialModel> list = materialService.getAllMaterials();
	    map.put("mlist", list);

	    return "viewmaterial";
	}     
}
