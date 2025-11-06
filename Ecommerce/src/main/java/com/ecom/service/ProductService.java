package com.ecom.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecom.model.Product;
import com.ecom.repo.ProductRepo;

@Service
public class ProductService {

	private ProductRepo repo;

	public ProductService(ProductRepo repo) {
		super();
		this.repo = repo;
	}

	public Product saveProduct(Product product) {
		return repo.save(product);
	}

	public Product searchProduct(int id) {
		return repo.findById(id).orElse(new Product());
	}

	public List<Product> getAllProducts() {
		return repo.findAll();
	}

	public void deleteById(int id) {
		repo.deleteById(id);
	}
}
