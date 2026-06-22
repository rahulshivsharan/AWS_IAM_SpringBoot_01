package com.aws.pr.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AwsConfig {
	
	@Value("${aws.access_key_id}")
	private String accessKey;
	
	@Value("${aws.secret_access_key}")
	private String secretKey;
	
	@Value("${aws.region}")
	private String region;

	
	public String getAccessKey() {
		return accessKey;
	}

	
	public void setAccessKey(String accessKey) {
		this.accessKey = accessKey;
	}

	
	public String getSecretKey() {
		return secretKey;
	}

	
	public void setSecretKey(String secretKey) {
		this.secretKey = secretKey;
	}

	
	public String getRegion() {
		return region;
	}

	
	public void setRegion(String region) {
		this.region = region;
	}	
	
	
}
