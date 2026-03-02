package com.realestate.admin.controller;

import com.realestate.admin.model.Plot;
import com.realestate.admin.service.AgentService;
import com.realestate.admin.service.BuyerService;
import com.realestate.admin.service.PlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class PlotController {

    @Autowired
    private PlotService plotService;
    
    @Autowired
    private AgentService agentService;
    
    @Autowired
    private BuyerService buyerService;

    @GetMapping("/plots")
    public String listPlots(Model model, @RequestParam(required = false) String search, @RequestParam(required = false) Plot.PlotStatus status) {
        if (search != null && !search.isEmpty() && status != null) {
            model.addAttribute("plots", plotService.searchPlotsWithStatus(search, status));
        } else if (search != null && !search.isEmpty()) {
            model.addAttribute("plots", plotService.searchPlots(search));
        } else if (status != null) {
            model.addAttribute("plots", plotService.getPlotsByStatus(status));
        } else {
            model.addAttribute("plots", plotService.getAllPlots());
        }
        return "manage-plots";
    }

    @GetMapping("/plots/add")
    public String addPlotForm(Model model, @RequestParam(required = false) String id) {
        if (id != null && !id.isEmpty()) {
            Plot plot = plotService.getPlotById(id);
            if (plot != null) {
                model.addAttribute("plot", plot);
                model.addAttribute("isEdit", true);
            } else {
                model.addAttribute("plot", new Plot());
                model.addAttribute("isEdit", false);
            }
        } else {
            model.addAttribute("plot", new Plot());
            model.addAttribute("isEdit", false);
        }
        model.addAttribute("agents", agentService.getAllAgents());
        model.addAttribute("buyers", buyerService.getAllBuyers());
        return "add-plot";
    }

    @PostMapping("/plots/save")
    public String savePlot(@ModelAttribute Plot plot) {
        plotService.savePlot(plot);
        return "redirect:/plots";
    }

    @GetMapping("/plots/delete")
    public String deletePlot(@RequestParam String id) {
        plotService.deletePlot(id);
        return "redirect:/plots";
    }

    @GetMapping("/plots/available")
    public String availablePlots(Model model, @RequestParam(required = false) String search) {
        try {
            List<Plot> availablePlots;
            if (search != null && !search.isEmpty()) {
                availablePlots = plotService.searchPlotsWithStatus(search, Plot.PlotStatus.Available);
            } else {
                availablePlots = plotService.getPlotsByStatus(Plot.PlotStatus.Available);
            }
            System.out.println("Fetched available plots: " + availablePlots.size());
            model.addAttribute("plots", availablePlots);
            return "available-plots";
        } catch (Exception e) {
            System.err.println("Error inside /plots/available route:");
            e.printStackTrace();
            throw e;
        }
    }
}
