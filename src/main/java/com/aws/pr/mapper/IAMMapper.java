package com.aws.pr.mapper;

import com.aws.pr.dto.IAMAccessKeyDTO;
import com.aws.pr.dto.IAMPolicyDTO;
import com.aws.pr.dto.IAMUserDTO;

import software.amazon.awssdk.services.iam.model.AccessKeyMetadata;
import software.amazon.awssdk.services.iam.model.AttachedPolicy;
import software.amazon.awssdk.services.iam.model.User;

public class IAMMapper {
	
	public static IAMUserDTO toUserDTO(User user) {
		return new IAMUserDTO(user.userName(), user.arn(), user.userId());
	}
	
	public static IAMPolicyDTO toPolicyDTO(AttachedPolicy policy) {
		return new IAMPolicyDTO(policy.policyName(), policy.policyArn());
	}
	
	
	public static IAMAccessKeyDTO toAccessKeyDTO(AccessKeyMetadata key) {
		return new IAMAccessKeyDTO(key.accessKeyId(), key.statusAsString());
	}
}
