package com.demo.Thymeleaf_Project.controller;

import com.demo.Thymeleaf_Project.entities.User;
import com.demo.Thymeleaf_Project.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

//Controller class handles http requests ,
// processes data and returns responses in the form of jsp view or json data
@Controller
public class MyController {

    @Autowired
    private UserService userService;

    //reference from index.html is given here
    @GetMapping("/registerPage")
    public String openRegisterPage(Model model){
        //model interface is used to pass data from the controller to the view,
        //allowing attributes to be added and accessed during rendering of the view ex- to the html page

        model.addAttribute("user",new User());
        //this will take us to the thymeleaf i.e html page in templates folder with this name
        return "register";
    }

    @PostMapping("/regForm")
    public String submitRegForm(@ModelAttribute("user") User user, Model model){
        boolean status = userService.registerUser(user);

        if(status){
            model.addAttribute("successMsg", "User registered successfully");

        }else{
            model.addAttribute("errorMsg", "User not registered due to some error");
        }
        return "register";
    }

    @GetMapping("/loginPage")
    public String openLoginPage(Model model){

        model.addAttribute("user",new User());
        return "login";
    }

    @PostMapping("/loginForm")
    public String submitLoginPage(@ModelAttribute("user") User user, Model model){

        User validUser = userService.loginUser(user.getEmail(), user.getPassword());

        if(validUser!=null){

            model.addAttribute("modelName", validUser.getName());
            return "profile";
        }else{

            model.addAttribute("errorMsg", "Invalid username or password");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request){

        HttpSession session =  request.getSession(false);

        if(session!=null){
            session.invalidate();
        }

        return "redirect:/loginPage";
    }



}
