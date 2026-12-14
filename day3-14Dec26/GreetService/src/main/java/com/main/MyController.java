package com.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	
	@Autowired
	private WelcomeFeignclient welcomeClient;

	@GetMapping("/greet")
	public String getGreetMsg() {
		String welcomeMsg=welcomeClient.getWelcomeMsg();
		String greetMsg="Good Morning!...";
		return greetMsg + welcomeMsg;
	}

}
