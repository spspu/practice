package app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class MyController {
	
	private final WelcomeFeignClient welcomeFeignClient;

	public MyController(WelcomeFeignClient welcomeFeignClient) {
		super();
		this.welcomeFeignClient = welcomeFeignClient;
	}
	 
	@GetMapping("/greet")
	public String getGreetMsg() {
		String welcomeMsg = welcomeFeignClient.getWelcomeMsg();
		String greetMsg="Good Morning ";
		return greetMsg+welcomeMsg;
	}

}
