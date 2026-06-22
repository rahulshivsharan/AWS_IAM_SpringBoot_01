package com.aws.pr.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.aws.pr.config.AwsConfig;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.http.urlconnection.UrlConnectionHttpClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.iam.IamClient;

@Component
public class IAMClientFactory {

	@Autowired
	private AwsConfig awsConfig;

	public IamClient setup() {
		AwsBasicCredentials awsBasicCredentials = AwsBasicCredentials.create(awsConfig.getAccessKey(),
																			 awsConfig.getSecretKey());
		return IamClient.builder()
						.httpClientBuilder(UrlConnectionHttpClient.builder())
						.credentialsProvider(StaticCredentialsProvider.create(awsBasicCredentials))
						.region(Region.AWS_GLOBAL)
						.build();
	}
}
