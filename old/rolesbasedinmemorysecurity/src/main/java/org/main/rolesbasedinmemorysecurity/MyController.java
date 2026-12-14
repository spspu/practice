package org.main.rolesbasedinmemorysecurity;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController {

    @GetMapping("/home")
    public String insert() {
        return "index";
    }

    @GetMapping("/admin")
    public String admin() {
        return "admin";
    }

    @GetMapping("/member")
    public String member() {
        return "member";
    }

    @GetMapping("/error")
    public String error() {
        return "error";
    }

    @GetMapping("/error/403")
    public String myerror(){
        return "myerror";
    }
}
