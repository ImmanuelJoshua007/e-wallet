package com.mercant.account.merchantService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mercant.account.merchantEntity.Merchant;
import com.mercant.account.merchantRepository.MerchantRepository;
import com.mercant.account.productEntity.Product;

@Service
public class MerchantService {
	
	@Autowired
	private MerchantRepository merchantRepository;



	public Merchant getMerchant(Integer id) {
		// TODO Auto-generated method stub
		return merchantRepository.findById(id).get();
	}

}
