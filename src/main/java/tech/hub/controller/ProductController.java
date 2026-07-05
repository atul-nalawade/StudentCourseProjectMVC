package tech.hub.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import tech.hub.model.Product;

@RestController
public class ProductController {

	List<Product> list = new ArrayList<Product>();
	
	@GetMapping("/viewprod")
	public Product getProduct()
	{
		Product p = new Product();
		p.setId(1);
		p.setName("mobile");
		p.setPrice(1000);
		return p;
	}
	
	@GetMapping("/viewallprod")
	public List<Product> getAllProduct()
	{
		list.add(new Product("TV",1,10000));
		list.add(new Product("Mobile",1,10000));
		list.add(new Product("Refrigerator",1,10000));
		
		return list;
	}
}
