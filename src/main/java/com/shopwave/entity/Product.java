package com.shopwave.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String productName;
	private String productCat;
	private String productColor;
	private String productImg;
	private String price;
	private String description;
	private String productCloudinaryImageId;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getProductCat() {
		return productCat;
	}
	public void setProductCat(String productCat) {
		this.productCat = productCat;
	}
	public String getProductColor() {
		return productColor;
	}
	public void setProductColor(String productColor) {
		this.productColor = productColor;
	}
	public String getProductImg() {
		return productImg;
	}
	public void setProductImg(String productImg) {
		this.productImg = productImg;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getProductCloudinaryImageId() {
		return productCloudinaryImageId;
	}
	public void setProductCloudinaryImageId(String productCloudinaryImageId) {
		this.productCloudinaryImageId = productCloudinaryImageId;
	}
	public Product(int id, String productName, String productCat, String productColor, String productImg, String price,
			String description, String productCloudinaryImageId) {
		super();
		this.id = id;
		this.productName = productName;
		this.productCat = productCat;
		this.productColor = productColor;
		this.productImg = productImg;
		this.price = price;
		this.description = description;
		this.productCloudinaryImageId = productCloudinaryImageId;
	}
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}


}
