package com.ecom.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.model.Product;
import com.ecom.service.ProductService;

@RestController
public class ProductController {

	private ProductService service;

	public ProductController(ProductService service) {
		super();
		this.service = service;
	}
	
	@PostMapping("/save")
	public ResponseEntity<?> saveProduct(@RequestBody Product product){
		Product obj = service.saveProduct(product);
		if(obj != null) {
			return new ResponseEntity<>("Product inserted successfully . . . ", HttpStatus.ACCEPTED);
		}
		else {
			return new ResponseEntity<>("Error in adding product", HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/findById/{id}")
	public ResponseEntity<?> searchProduct(@PathVariable int id){
		Product product = service.searchProduct(id);
		if(product.getId() != 0) {
			return new ResponseEntity<>(product, HttpStatus.FOUND);
		}
		else {
			return new ResponseEntity<>("Invalid product id", HttpStatus.NOT_FOUND);
		}
	}
	
	@GetMapping("/findAll")
	public ResponseEntity<?> getAllProducts(){
		List<Product> proList = service.getAllProducts();
		if(proList.size() != 0) {
			return new ResponseEntity<>(proList, HttpStatus.FOUND);
		}
		else {
			return new ResponseEntity<>("No products to display", HttpStatus.NOT_FOUND);
		}
	}
	
	@PutMapping("/update")
	public ResponseEntity<?> updateProduct(@RequestBody Product product){
		Product obj = service.searchProduct(product.getId());
		if(obj.getId() != 0) {
			service.saveProduct(product);
			return new ResponseEntity<>("Product updated . . . ", HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>("Invalid product id", HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<?> deleteById(@PathVariable int id){
		Product obj = service.searchProduct(id);
		if(obj.getId() != 0) {
			service.deleteById(id);
			return new ResponseEntity<>("Product deleted . . . ", HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>("Invalid product id", HttpStatus.BAD_REQUEST);
		}
	}
}
