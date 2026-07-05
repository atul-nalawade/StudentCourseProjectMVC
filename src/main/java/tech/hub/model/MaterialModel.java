package tech.hub.model;

import org.springframework.web.multipart.MultipartFile;

public class MaterialModel {

	private int id;
	private String name;
	private String fileName;
	private MultipartFile material;
	 private String courseName;   // <-- Add this

	    public String getCourseName() {
	        return courseName;
	    }

	    public void setCourseName(String courseName) {
	        this.courseName = courseName;
	    }
	public int getId() {
		return id; 
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public MultipartFile getMaterial() {
		return material;
	}
	public void setMaterial(MultipartFile material) {
		this.material = material;
	}

	public String getFileName() {
	    return fileName;
	}

	public void setFileName(String fileName) {
	    this.fileName = fileName;
	}
}
