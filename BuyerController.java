package com.realestate.admin.controller;

import com.realestate.admin.model.Buyer;
import com.realestate.admin.service.BuyerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BuyerController {

    @Autowired
    private BuyerService buyerService;

    @GetMapping("/buyers")
    public String listBuyers(Model model, @RequestParam(required = false) Long id) {
        model.addAttribute("buyers", buyerService.getAllBuyers());
        if (id != null) {
            model.addAttribute("buyer", buyerService.getBuyerById(id));
            model.addAttribute("isEdit", true);
        } else {
            model.addAttribute("buyer", new Buyer());
            model.addAttribute("isEdit", false);
        }
        return "buyers";
    }

    @PostMapping("/buyers/save")
    public String saveBuyer(@ModelAttribute Buyer buyer) {
        buyerService.saveBuyer(buyer);
        return "redirect:/buyers";
    }

    @GetMapping("/buyers/delete")
    public String deleteBuyer(@RequestParam Long id) {
        buyerService.deleteBuyer(id);
        return "redirect:/buyers";
    }
}
