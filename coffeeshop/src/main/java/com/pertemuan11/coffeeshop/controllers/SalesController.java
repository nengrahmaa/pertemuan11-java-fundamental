package com.pertemuan11.coffeeshop.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.pertemuan11.coffeeshop.models.Sales;
import com.pertemuan11.coffeeshop.repositories.BaristaRepository;
import com.pertemuan11.coffeeshop.repositories.CoffeeRepository;
import com.pertemuan11.coffeeshop.repositories.SalesRepository;

@Controller
public class SalesController {
    @Autowired
    private SalesRepository salesRepository;

    @GetMapping("sales")
    public String showSales(Model model) {
        model.addAttribute("sales", salesRepository.findAll());
        return "show-sales";
    }

    @Autowired
    private CoffeeRepository coffeeRepository;

    @Autowired
    private BaristaRepository baristaRepository;

    @GetMapping("add-sales")
    public String addSales(Model model) {
        Sales sales = new Sales();
        model.addAttribute("sales", sales);
        model.addAttribute("kopi", coffeeRepository.findAll());
        model.addAttribute("baris", baristaRepository.findAll());
        return "save-sales";
    }

    @PostMapping("save-sale")
    public String saveSales(Sales sales) {
        salesRepository.save(sales);
        return "redirect:/sales";
    }
}
