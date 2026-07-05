package tech.hub.config;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

public class WebAppInitializer implements WebApplicationInitializer {

	@Override
	public void onStartup(ServletContext servletContext) throws ServletException {
		
		AnnotationConfigWebApplicationContext context = new AnnotationConfigWebApplicationContext();
		context.register(MVCConfig.class);
		
		DispatcherServlet ds = new DispatcherServlet(context);
		ServletRegistration.Dynamic servlet = servletContext.addServlet("dispatcher", ds);
		
		MultipartConfigElement config = new MultipartConfigElement("D:/aug2025",10485760,20571520,0); 
		
		servlet.setMultipartConfig(config); 
		servlet.setLoadOnStartup(1);   
		servlet.addMapping("/");    
	}  
}
