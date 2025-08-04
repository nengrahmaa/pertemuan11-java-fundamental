package com.pertemuan11.coffeeshop.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.pertemuan11.coffeeshop.repositories.BaristaRepository;
import com.pertemuan11.coffeeshop.models.Barista;

@Controller
public class BaristaController {
    @Autowired
    private BaristaRepository BaristaRepository;

    @GetMapping("/show-barista")
    public String showBarista(Model model) {
        model.addAttribute("barista", BaristaRepository.findAll());
        return "show-barista";
    }

    @GetMapping("add-barista")
    public String addBarista(Model model, Barista barista){
        model.addAttribute("barista", barista);
        return "add-barista";
    }

    @PostMapping("add-barista")
    public String addBarista(Barista barista){
        BaristaRepository.save(barista);
        return "redirect:/show-barista";
    }

}