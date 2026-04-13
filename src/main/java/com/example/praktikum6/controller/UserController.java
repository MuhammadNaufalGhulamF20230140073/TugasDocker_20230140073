package com.example.praktikum6.controller;

import com.example.praktikum6.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class UserController {

    List<User> dataUser = new ArrayList<>();

    // LOGIN PAGE
    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    // PROSES LOGIN
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {

        System.out.println("USERNAME: " + username);
        System.out.println("PASSWORD: " + password);

        if ("admin".equals(username) && "20230140073".equals(password)) {
            return "redirect:/home";
        } else {
            model.addAttribute("error", "Login gagal, username atau password salah");
            return "login";
        }
    }

    // HOME
    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("data", dataUser);
        return "home";
    }

    // FORM
    @GetMapping("/form")
    public String form() {
        return "form";
    }

    // SUBMIT FORM
    @PostMapping("/form")
    public String submit(@RequestParam String nama,
                         @RequestParam String nim,
                         @RequestParam String jenisKelamin) {

        dataUser.add(new User(nama, nim, jenisKelamin));
        return "redirect:/home";
    }
}