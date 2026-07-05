package tech.hub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan(basePackages= {"tech.hub"})
@EnableWebMvc
public class MVCConfig {

	@Bean
	public InternalResourceViewResolver viewResolver()
	{
		InternalResourceViewResolver resolver = new InternalResourceViewResolver();
		resolver.setPrefix("/WEB-INF/views/");
		resolver.setSuffix(".jsp");
		return resolver;
	} 
	@Bean(name = "dataSource")
	public DriverManagerDataSource getDataSource()
	{
		DriverManagerDataSource ds = new DriverManagerDataSource();
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUrl("jdbc:mysql://localhost:3306/studentcourcedb"); 
		 ds.setUsername("root");
		ds.setPassword("AtulPatil@2002");
		return ds;
	}
	@Bean(name ="template") 
	public JdbcTemplate getTemplate()
	{
		return new JdbcTemplate(this.getDataSource());
	}
	
	@Bean(name = "multipartResolver")
	public MultipartResolver multipartResolver() {
	    return new StandardServletMultipartResolver();
	}
	
}
