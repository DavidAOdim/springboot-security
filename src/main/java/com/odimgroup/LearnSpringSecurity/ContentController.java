package com.odimgroup.LearnSpringSecurity;

import com.odimgroup.LearnSpringSecurity.model.MyUserDetailService;
import com.odimgroup.LearnSpringSecurity.webtoken.JwtService;
import com.odimgroup.LearnSpringSecurity.webtoken.LoginForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ContentController {

    @Autowired
    private AuthenticationManager authenticationManager; //helps us authenticate by username and pw
    @Autowired
    private JwtService jwtService;
    @Autowired
    private MyUserDetailService myUserDetailService;

    @GetMapping("/home")
    public String handleWelcome() {
        return "forward:/index.html";
    }

    //automatically reads code from templates folder
    @GetMapping("/admin/home")
    public String handleAdminHome() {
        return "admin";
    }

    @GetMapping("/user/home")
    public String handleUserHome() {
        return "user";
    }

    @GetMapping("/login")
    public String handleLogin() {
        return "custom_login";
    }

    @PostMapping("/authenticate")
    @ResponseBody //tells spring boot to return the string directly not a template
    public String authenticateAndGetToken(@RequestBody LoginForm loginForm) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginForm.username(), loginForm.password()
        ));
        if (authentication.isAuthenticated()) {
            return jwtService.generateToken(myUserDetailService.loadUserByUsername(loginForm.username()));
        } else {
            throw new UsernameNotFoundException("Invalid credentials");
        }
    }
}
