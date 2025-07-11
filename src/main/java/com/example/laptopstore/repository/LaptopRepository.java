package com.example.laptopstore.repository;

import com.example.laptopstore.model.Laptop;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface LaptopRepository extends MongoRepository<Laptop, String> {
    List<Laptop> findByCategory(String category);
}
