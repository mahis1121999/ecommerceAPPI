package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.exception.ResourceNotFoundException;
import com.app.model.Product;
import com.app.repository.ProductRepository;

@Service
public class ProductService  {
	
	
   @Autowired
   private ProductRepository productRepository;
   
   public Product addProduct(Product product) {
	   return productRepository.save(product);
	   
   }

   public List<Product> getallProduct(Product product) {
	// TODO Auto-generated method stub
	return productRepository.findAll();
   }

   public Product getProductById(Long id) {
	
	return  productRepository.findById(id)
			
			
	.orElseThrow (() ->new ResourceNotFoundException("Product not Found"));
   }
   
   public Product updateProduct(Long id, Product updatedProduct)
	{
		Product product =getProductById(id);
		
	product.setProductName(updatedProduct.getProductName());
	product.setPrice(updatedProduct.getPrice());
	product.setQuantity(updatedProduct.getQuantity());
	return productRepository.save(product);
	
	
		
	}
   
   public void   deleteProduct(Long id)
   {
	    productRepository.deleteById(id);
   }
	 
   
}
