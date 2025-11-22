package com.mercant.account.merchantController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mercant.account.merchantEntity.Merchant;
import com.mercant.account.merchantService.MerchantService;
import com.mercant.account.productEntity.Product;

@RestController
@RequestMapping("/merchant")
public class MerchantController {
	
	@Autowired
	public MerchantService merchantService; 
	

	
	@GetMapping("/{id}")
	public Merchant getProduct(Integer id) {
		return merchantService.getMerchant(id);
	}
	
}
