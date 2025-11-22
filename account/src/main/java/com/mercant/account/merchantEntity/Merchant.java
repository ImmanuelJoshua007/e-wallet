package com.mercant.account.merchantEntity;

import java.util.List;

import com.mercant.account.productEntity.Product;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Merchant {
	
	@Id
	private int merchantId;
	private String merchantName;
	private List<Product> productList;
	

}
