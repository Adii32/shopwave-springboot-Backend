package com.shopwave.config;
import org.springframework.beans.factory.annotation.Value;

import com.cloudinary.Cloudinary;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cloudinary.utils.ObjectUtils;

@Configuration
public class ProjectConfig {
	@Value("${config.cloudinary.cloud.name}")
	private String cloudname;
	@Value("${config.cloudinary.cloud.secret}")
private String apisecret;
@Value("${config.cloudinary.cloud.key}")
private String apikey ;

	@Bean
	public Cloudinary cloudinary() {
		return new Cloudinary(
		ObjectUtils.asMap(
"cloud_name" , cloudname,
"api_secret" , apisecret,
"api_key" , apikey

		)


		);
		
				
		}
				
				
	}


