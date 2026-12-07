package com.example.demo.controller;

import com.example.demo.dto.ProductDTO;
import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping("/")
    public String home(Model model) {
        Pageable pageable = PageRequest.of(0, 10, Sort.by("price").ascending());
        Page<Product> products = productRepository.findAllByOrderByPriceAsc(pageable);
        List<Category> categories = categoryRepository.findAll();

        model.addAttribute("products", products.getContent());
        model.addAttribute("categories", categories);
        return "home";
    }

    @GetMapping("/category/{id}")
    public String categoryProducts(@PathVariable Long id, Model model) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Pageable pageable = PageRequest.of(0, 10, Sort.by("price").ascending());
        Page<Product> products = productRepository.findByCategoryId(id, pageable);

        model.addAttribute("category", category);
        model.addAttribute("products", products.getContent());
        return "category-products";
    }
}
