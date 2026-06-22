package com.aws.pr.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.aws.pr.dto.AttachPolicyResponseDTO;
import com.aws.pr.dto.IAMAccessKeyDTO;
import com.aws.pr.dto.IAMPolicyDTO;
import com.aws.pr.dto.IAMUserDTO;
import com.aws.pr.factory.IAMClientFactory;
import com.aws.pr.mapper.IAMMapper;

import software.amazon.awssdk.services.iam.IamClient;
import software.amazon.awssdk.services.iam.model.AttachUserPolicyRequest;
import software.amazon.awssdk.services.iam.model.AttachUserPolicyResponse;
import software.amazon.awssdk.services.iam.model.CreateUserRequest;
import software.amazon.awssdk.services.iam.model.CreateUserResponse;
import software.amazon.awssdk.services.iam.model.IamRequest;
import software.amazon.awssdk.services.iam.model.ListAccessKeysRequest;
import software.amazon.awssdk.services.iam.model.ListAccessKeysResponse;
import software.amazon.awssdk.services.iam.model.ListAttachedUserPoliciesRequest;
import software.amazon.awssdk.services.iam.model.ListAttachedUserPoliciesResponse;
import software.amazon.awssdk.services.iam.model.ListUsersResponse;
import software.amazon.awssdk.services.iam.model.NoSuchEntityException;
import software.amazon.awssdk.services.iam.model.User;

@Service
public class IAMServices {
	
	
	private final IAMClientFactory clientFactory;
	
	public IAMServices(IAMClientFactory clientFactory) {
		this.clientFactory = clientFactory;
	}

	
	public List<IAMUserDTO> listUsers() {
		IamClient iam = clientFactory.setup();
		ListUsersResponse userResponse = iam.listUsers();
		List<User> users = userResponse.users();
		List<IAMUserDTO> userList = users.stream()
										 .map(IAMMapper::toUserDTO)
										 .collect(Collectors.toList());		
		return userList;
	}
	
	public List<IAMPolicyDTO> listUserPolicies(String username){
		IamClient iam = clientFactory.setup();
		ListAttachedUserPoliciesRequest userPolicyRequest = ListAttachedUserPoliciesRequest.builder().userName(username).build();
		ListAttachedUserPoliciesResponse userPolicyResponse =  iam.listAttachedUserPolicies(userPolicyRequest);
		List<IAMPolicyDTO> policyList = userPolicyResponse.attachedPolicies().stream()
																			 .map(IAMMapper::toPolicyDTO)
																			 .collect(Collectors.toList()); 
		
		
		return policyList;
	}
	
	public List<IAMAccessKeyDTO> listAccessKeys(String username){
		IamClient iam = clientFactory.setup();
		ListAccessKeysRequest listAccessKeysRequest = ListAccessKeysRequest.builder().userName(username).build();
	 	ListAccessKeysResponse accessKeysResponse = iam.listAccessKeys(listAccessKeysRequest);
	 	List<IAMAccessKeyDTO> accessKeyList = accessKeysResponse.accessKeyMetadata()
	 															.stream()
						 										.map(IAMMapper::toAccessKeyDTO)
						 										.collect(Collectors.toList());
	 	
	 	return accessKeyList;
	}
	
	public IAMUserDTO createUser(String username) {
		IamClient iam = clientFactory.setup();
		IamRequest iamRequest = CreateUserRequest.builder().userName(username).build();
		CreateUserRequest createUserRequest = (CreateUserRequest) iamRequest;
		CreateUserResponse createUserResponse = iam.createUser(createUserRequest);
		User user = createUserResponse.user();
		
		IAMUserDTO userDTO = new IAMUserDTO(user.userName(), 
											user.arn(), 
											user.userId());
		
		return userDTO;
	}
	
	
	public AttachPolicyResponseDTO attachPolicyToUser(String username, String policyArn) {
		try {
			AttachUserPolicyRequest request = AttachUserPolicyRequest.builder()
					 .userName(username)
					 .policyArn(policyArn)
					 .build();
			IamClient iam = clientFactory.setup();
			AttachUserPolicyResponse response = iam.attachUserPolicy(request);

			return new AttachPolicyResponseDTO(username, policyArn, "SUCCESS", "Policy attached successfully");
		}catch(NoSuchEntityException ex) {
			return new AttachPolicyResponseDTO(username, policyArn, "FAILED", "User or policy does not exist");
		}catch(Exception e) {
			return new AttachPolicyResponseDTO(username, policyArn, "ERROR", e.getMessage());
		}
		
	}
}
