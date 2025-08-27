package com.shopwave.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.shopwave.entity.Product;
import com.shopwave.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	@Autowired
	private ProductService productService;
	@PostMapping("/create")
	public ResponseEntity<Product> createProduct(@ModelAttribute Product product,@RequestParam("imageFile") MultipartFile imageFile) throws IOException
	{
		Product savedProduct = productService.createProduct(product , imageFile);
		return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);
	}
}

