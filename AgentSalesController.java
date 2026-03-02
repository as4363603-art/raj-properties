package com.realestate.admin.controller;

import com.realestate.admin.model.Agent;
import com.realestate.admin.model.Plot;
import com.realestate.admin.repository.AgentRepository;
import com.realestate.admin.repository.PlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/agent/sales")
public class AgentSalesController {

    @Autowired
    private PlotRepository plotRepository;

    @Autowired
    private AgentRepository agentRepository;

    @GetMapping
    public String viewSalesDashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        Agent agent = agentRepository.findByUsername(username);
        if (agent == null) {
            return "redirect:/login";
        }

        List<Plot> agentPlots = plotRepository.findByAgentName(agent.getAgentName());

        BigDecimal totalSalesValue = BigDecimal.ZERO;
        BigDecimal totalCommission = BigDecimal.ZERO;

        for (Plot plot : agentPlots) {
            if (plot.getPrice() != null) {
                totalSalesValue = totalSalesValue.add(plot.getPrice());
            }
            if (plot.getCommission() != null) {
                totalCommission = totalCommission.add(plot.getCommission());
            }
        }

        model.addAttribute("plots", agentPlots);
        model.addAttribute("totalSalesValue", totalSalesValue);
        model.addAttribute("totalCommission", totalCommission);
        model.addAttribute("totalPlots", agentPlots.size());
        model.addAttribute("agentName", agent.getAgentName());

        return "agent-sales";
    }
}
