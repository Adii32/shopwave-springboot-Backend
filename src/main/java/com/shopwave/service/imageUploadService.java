

package com.shopwave.service;

import java.io.IOException;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;
import com.shopwave.config.AppConstants;
import com.shopwave.info.ImageInfo;

@Service
public class imageUploadService {
  private Cloudinary cloudinary;

    public imageUploadService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }
    
    public ImageInfo upload(MultipartFile file) throws IOException {
   Map result =cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
   ImageInfo imageInfo = new ImageInfo(
		    result.get("public_id").toString(),
		    result.get("secure_url").toString(),
		    result.get("format").toString()
		);

   return imageInfo;
   
    }
    public String generateImageUrl(String publicId) {
    	return cloudinary.url().generate(publicId);
    }
    public String generateTransformImageUrl(String publicId) {
    	return cloudinary.
    			url()
    			.transformation(new Transformation().width(AppConstants.CLOUDINARY_IMAGE_WIDTH).height(AppConstants.CLOUDINARY_IMAGE_HEIGHT).crop(AppConstants.CLOUDINARY_IMAGE_CROP)).generate(publicId);
    }

}
