package com.main;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="WELCOMESERVICE")
public interface WelcomeFeignclient {
	
	@GetMapping("/welcome")
	public String getWelcomeMsg();
}
