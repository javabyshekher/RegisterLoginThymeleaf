package in.ashokit.app.controller;

import in.ashokit.app.entity.User;
import in.ashokit.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {
    @Autowired
    UserService service;

    @GetMapping(value = "/")
    public String returnIndexPage() {
        return "index";
    }

    @GetMapping(value = "/register")
    public String returnRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping(value = "/register")
    public String registerUser(@ModelAttribute("user")User user, Model model) {
        boolean flag = service.registerUser(user);
        if(flag == false) {
            model.addAttribute("user", new User());
            model.addAttribute("message", "Username already exist! try again");
            return "register";
        }
        else {
            model.addAttribute("message", "User registration success");
            return "success";
        }
    }

    @GetMapping(value = "/login")
    public String returnLoginPage(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    @PostMapping(value = "/login")
    public String loginUser(@ModelAttribute("user")User user, Model model) {
        User userFromService = service.loginUser(user);
        if(userFromService != null) {
            model.addAttribute("username", userFromService.getUsername());
            return "welcome";
        }
        else {
            model.addAttribute("user", new User());
            model.addAttribute("message", "Email or password is incorrect");
            return "login";
        }
    }

}
