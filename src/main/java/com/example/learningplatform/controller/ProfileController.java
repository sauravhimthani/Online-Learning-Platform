package com.example.learningplatform.controller;

import com.example.learningplatform.model.User;
import com.example.learningplatform.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.security.Principal;

@Controller
public class ProfileController {

    private UserService userService;

    private PasswordEncoder passwordEncoder;

    private UserDetailsService userDetailsService;

    @Autowired
    public ProfileController(UserService userService,PasswordEncoder passwordEncoder,UserDetailsService userDetailsService){
        this.userService=userService;
        this.passwordEncoder=passwordEncoder;
        this.userDetailsService=userDetailsService;
    }

    @GetMapping("/profile")
    public String showProfile(Model model, Principal principal){
        String email= principal.getName();
        model.addAttribute("user",userService.getUserByEmail(email));
        return "profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@Valid @ModelAttribute("user") User user, BindingResult result, Principal principal){

        if(result.hasErrors())
        {
            System.out.println("has errors");
            return "profile";
        }

        String email = principal.getName();
        User existingUser = userService.getUserByEmail(email);

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        if (user.getPassword()!=null) {
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        userService.save(existingUser);

        updateAuthentication(existingUser);

        return "redirect:/profile?success";
    }

    private void updateAuthentication(User user) {

        UserDetails userDetails= userDetailsService.loadUserByUsername(user.getEmail());

        Authentication auth=new UsernamePasswordAuthenticationToken(
                userDetails.getUsername(),userDetails.getPassword(),userDetails.getAuthorities()
        );

        SecurityContextHolder.getContext().setAuthentication(auth);

    }

    @InitBinder
    public void initBinder(WebDataBinder dataBinder){

        StringTrimmerEditor stringTrimmerEditor=new StringTrimmerEditor(true);
        dataBinder.registerCustomEditor(String.class,stringTrimmerEditor);

    }

}
