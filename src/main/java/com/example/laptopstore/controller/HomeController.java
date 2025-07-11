package com.example.laptopstore.controller;

import com.example.laptopstore.repository.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @Autowired
    private LaptopRepository laptopRepository;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("businessLaptops", laptopRepository.findByCategory("Business"));
        model.addAttribute("gamingLaptops", laptopRepository.findByCategory("Gaming"));
        model.addAttribute("studentLaptops", laptopRepository.findByCategory("Student"));
        return "home";
    }
}
