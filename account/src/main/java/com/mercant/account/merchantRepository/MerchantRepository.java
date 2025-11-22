package com.mercant.account.merchantRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mercant.account.merchantEntity.Merchant;
import com.mercant.account.productEntity.Product;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant,Integer> {
	
	public Optional<Merchant> findById(Integer id);

}
