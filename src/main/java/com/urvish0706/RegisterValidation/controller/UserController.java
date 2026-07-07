package com.urvish0706.RegisterValidation.controller;

import com.urvish0706.RegisterValidation.model.UserEntity;
import com.urvish0706.RegisterValidation.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/register")
    public String showRegisterPage(Model model){

        model.addAttribute("user", new UserEntity());

        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@Valid @ModelAttribute("user") UserEntity user, BindingResult bindingResult, Model model){

        if(bindingResult.hasErrors()){
            return "register";
        }

        if(userService.isUserExist(user.getEmail())){
            model.addAttribute("email_exist_error","Email Already Registered.");
            return "register";
        }

        UserEntity newUser = userService.addUser(user).getBody();

        model.addAttribute("success_message","Register Successfull");
        model.addAttribute("user",newUser);



        return "success";

    }


}
