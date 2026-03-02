package com.realestate.admin.controller;

import com.realestate.admin.model.Plot;
import com.realestate.admin.service.PlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Controller
public class ReportController {

    @Autowired
    private PlotService plotService;

    @GetMapping("/reports")
    public String viewReports(Model model,
                              @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                              @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        
        List<Plot> reports;
        if (startDate != null && endDate != null) {
            reports = plotService.getPlotsByDateRange(startDate, endDate);
        } else {
            reports = plotService.getAllPlots();
        }

        BigDecimal totalRevenue = reports.stream()
                .filter(p -> p.getStatus() == Plot.PlotStatus.Sold_Out)
                .map(Plot::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long soldCount = reports.stream().filter(p -> p.getStatus() == Plot.PlotStatus.Sold_Out).count();
        long availableCount = reports.stream().filter(p -> p.getStatus() == Plot.PlotStatus.Available).count();

        model.addAttribute("reports", reports);
        model.addAttribute("totalRevenue", totalRevenue);
        model.addAttribute("soldCount", soldCount);
        model.addAttribute("availableCount", availableCount);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);

        return "reports";
    }
}
