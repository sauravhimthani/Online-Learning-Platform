package com.example.learningplatform.controller;

import com.example.learningplatform.model.User;
import com.example.learningplatform.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private UserService userService;

    @Autowired
    public AuthController(UserService userService){
        this.userService=userService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model){

        model.addAttribute("user",new User());
        return "register";

    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user")User user, BindingResult result,
                                Model model){

        if(result.hasErrors())
        {
            System.out.println("has errors");
            return "register";
        }

        if (userService.getUserByEmail(user.getEmail())!=null) {
            result.rejectValue("email", null, "An account already exists with this email");
        }

        userService.registerUser(user);
        model.addAttribute("successMessage","Registration successful! Please login.");
        return "login";
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "error",required = false)String error,Model model)
    {
        if (error!=null){
            model.addAttribute("errorMessage","Invalid username or password");
        }
        return "login";
    }

}
