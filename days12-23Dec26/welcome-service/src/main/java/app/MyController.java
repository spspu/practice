package app;

import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class MyController {
	
	private final Environment env;
	
	public MyController(Environment env) {
		super();
		this.env = env;
	}

	@GetMapping("/welcome")
	public String getWelcomeMsg() {
		String port = env.getProperty("server.port");
		String msg="Welcome to coding!! ("+port+")";
		return msg;
	}

}
