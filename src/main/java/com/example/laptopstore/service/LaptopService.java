package com.example.laptopstore.service;

import com.example.laptopstore.model.Laptop;
import com.example.laptopstore.repository.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LaptopService {
    
    @Autowired
    private LaptopRepository laptopRepository;
    
    public List<Laptop> getAllLaptops() {
        return laptopRepository.findAll();
    }
    
    public List<Laptop> getLaptopsByCategory(String category) {
        return laptopRepository.findByCategory(category);
    }
    

}
