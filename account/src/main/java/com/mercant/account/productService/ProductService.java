package com.mercant.account.productService;

import com.mercant.account.productEntity.Product;
import com.mercant.account.productRepository.ProductRepository;

public class ProductService {
	
	public ProductRepository productRepository;
	
	public Product save(Product product) {
		return productRepository.save(product);
		
	}

}
