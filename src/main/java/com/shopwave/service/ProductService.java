package com.shopwave.service;

import java.io.IOException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.shopwave.Repostitory.ProductRepo;
import com.shopwave.entity.Product;
import com.shopwave.info.ImageInfo;

@Service
public class ProductService {
	@Autowired
private ProductRepo productRepo;
	@Autowired
	private imageUploadService imageUploadService;
	public Product createProduct(Product product ,MultipartFile imageFile) throws IOException {
		
		        
		        ImageInfo imageUrl = imageUploadService.upload(imageFile);

		 
		        product.setProductImg(imageUrl.securedUrl());
		        product.setProductCloudinaryImageId(imageUrl.publicId());

		 
		        return productRepo.save(product);
		
		
	}

}
