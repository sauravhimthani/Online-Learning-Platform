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
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    UserService userService=new UserService();

    @Autowired
    public AdminController(UserService userService){
        this.userService=userService;
    }

    @GetMapping("/registerAdmin")
    public String showRegistrationForm(Model model){

        model.addAttribute("admin",new User());
        return "register-admin";

    }

    @PostMapping("/registerAdmin")
    public String registerUser(@Valid @ModelAttribute("admin")User user, BindingResult result,
                               Model model){
        if(result.hasErrors())
        {
            System.out.println("has errors");
            return "register-admin";
        }

        user.setRole("ADMIN");
        userService.registerUser(user);
        model.addAttribute("successMessage","Registration successful! Please login.");
        return "redirect:/dashboard";
    }

}
