package com.realestate.admin.controller;

import com.realestate.admin.service.PlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private PlotService plotService;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalPlots", plotService.getTotalPlots());
        model.addAttribute("soldPlots", plotService.getSoldPlotsCount());
        model.addAttribute("availablePlots", plotService.getAvailablePlotsCount());
        model.addAttribute("totalRevenue", plotService.getTotalRevenue());
        return "dashboard";
    }
}
