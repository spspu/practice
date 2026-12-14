package org.main;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class MyController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtToken jwtToken;

    @GetMapping("/login")
    public ResponseEntity<JwtAuthResponse> login(@RequestBody JwtAuthRequest jwtAuthRequest){
        String username = jwtAuthRequest.getUsername();
        String password = jwtAuthRequest.getPassword();
        UserDetails userDetails = authenticate(username, password);
        //now generate token on the basis of userdetails
        String token = jwtToken.generateToken(userDetails);
        JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
        jwtAuthResponse.setToken(token);
        return new ResponseEntity<>(jwtAuthResponse, HttpStatus.OK);
    }

    public UserDetails authenticate(String username, String password) {
        UsernamePasswordAuthenticationToken userPass = new UsernamePasswordAuthenticationToken(username,password);
        Authentication authenticate = authenticationManager.authenticate(userPass);
        UserDetails userDetails =(UserDetails) authenticate.getPrincipal();
        return userDetails;
    }


    @GetMapping("/home")
    public String index(){
        return "index";
    }
    @GetMapping("/admin")
    public ResponseEntity<String> admin(){
        return ResponseEntity.ok("ADMIN ALLOWED");
    }
    @GetMapping("/member")
    public ResponseEntity<String> member(){
        return ResponseEntity.ok("MEMBER ALLOWED");
    }

    @GetMapping("/error/403")
    public String myerror(){
        return "myerror";
    }
}
