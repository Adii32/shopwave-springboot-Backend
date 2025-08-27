package com.shopwave.controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.shopwave.info.ImageInfo;
import com.shopwave.service.imageUploadService;

@RestController
@RequestMapping("/cloudinary/upload")
public class CloudinaryImageUploadController {
	@Autowired
	private imageUploadService imageUploadService;
	@PostMapping
	public ResponseEntity<ImageInfo> uploadImage(@RequestParam("image")MultipartFile file ) throws IOException{
		ImageInfo data = this.imageUploadService.upload(file);
		return new ResponseEntity<>(data,HttpStatus.OK);
		
		
	}

}
