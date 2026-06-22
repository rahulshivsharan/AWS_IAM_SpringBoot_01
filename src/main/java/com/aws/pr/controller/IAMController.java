package com.aws.pr.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aws.pr.dto.AttachPolicyRequestDTO;
import com.aws.pr.dto.AttachPolicyResponseDTO;
import com.aws.pr.dto.IAMAccessKeyDTO;
import com.aws.pr.dto.IAMPolicyDTO;
import com.aws.pr.dto.IAMUserDTO;
import com.aws.pr.services.IAMServices;


@RestController
@RequestMapping("/iam")
public class IAMController {
	
	@Autowired
	private IAMServices iamService;	
	
	
	@GetMapping("/hi")
	public Map<String, String> sayHi(){
		Map<String, String> messageMap = new HashMap<String, String>();
		messageMap.put("message", "Hello IAM");
		return messageMap;
	}
	
	@GetMapping("/users")
	public List<IAMUserDTO> fetchUsers(){
		return iamService.listUsers();
	}
	
	@GetMapping("/users/{userName}/policy")
	public List<IAMPolicyDTO> getPolicies(@PathVariable String userName){
		return iamService.listUserPolicies(userName);
	}
	
	@GetMapping("/users/{userName}/keys")
	public List<IAMAccessKeyDTO> getKeys(@PathVariable String userName){
		return iamService.listAccessKeys(userName);
	}
	
	
	@PostMapping("/users/{userName}")
	public IAMUserDTO createUser(@PathVariable String userName){
		return iamService.createUser(userName);
	}
	
	@PostMapping("/users/{userName}/policy")
	public AttachPolicyResponseDTO attachpolicy(@PathVariable String userName, @RequestBody AttachPolicyRequestDTO request) {
		return iamService.attachPolicyToUser(userName, request.getPolicyArn());
	}
}
