package com.shopwave.info;

public record ImageInfo(String publicId, String securedUrl, String format) {

	public String publicId() {
		return publicId;
	}

	public String securedUrl() {
		return securedUrl;
	}

	public String format() {
		return format;
	}


}
