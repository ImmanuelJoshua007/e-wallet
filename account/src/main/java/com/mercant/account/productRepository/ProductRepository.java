package com.mercant.account.productRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mercant.account.productEntity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer>{

	Product save(Product product);

}
