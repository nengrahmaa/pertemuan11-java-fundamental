package com.pertemuan11.coffeeshop.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.pertemuan11.coffeeshop.repositories.CoffeeRepository;
import com.pertemuan11.coffeeshop.models.Coffee;

@Controller
public class CoffeeController {
    @Autowired
    private CoffeeRepository CoffeeRepository;

    @GetMapping("/show-coffee")
    public String showCoffee(Model model) {
        model.addAttribute("coffee", CoffeeRepository.findAll());
        return "show-coffee";
    }

    @GetMapping("add-coffee")
    public String addCoffee(Model model, Coffee Coffee) {
        model.addAttribute("coffee", Coffee);
        return "add-coffee";
    }

    @PostMapping("add-coffee")
    public String addCoffee(Coffee Coffee) {
        CoffeeRepository.save(Coffee);
        return "redirect:/show-coffee";
    }

    @GetMapping("/search")
    public String searchByName(@RequestParam(name = "search") String merk, Model model) {
        List<Coffee> coffees = CoffeeRepository.findByMerkContainingIgnoreCase(merk);
        model.addAttribute("coffee", coffees);
        return "show-coffee";
    }

    @GetMapping("/sort-by-merk-asc")
    public String sortByMerkAsc(Model model) {
        List<Coffee> coffees = CoffeeRepository.findAllByOrderByMerkAsc();
        model.addAttribute("coffee", coffees);
        return "show-coffee";
    }

    @GetMapping("/sort-by-type-desc")
    public String sortByMerkDsc(Model model) {
        List<Coffee> coffees = CoffeeRepository.findAllByOrderByTypeDesc();
        model.addAttribute("coffee", coffees);
        return "show-coffee";
    }

}