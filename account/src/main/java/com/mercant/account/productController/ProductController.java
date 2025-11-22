package com.mercant.account.productController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mercant.account.productEntity.Product;
import com.mercant.account.productService.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	public ProductService productService;
	
	@PostMapping("/product")
	public Product post(Product product) {
		return productService.save(product);
	}

}
