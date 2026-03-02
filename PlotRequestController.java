package com.realestate.admin.controller;

import com.realestate.admin.model.Plot;
import com.realestate.admin.model.PlotRequest;
import com.realestate.admin.repository.PlotRepository;
import com.realestate.admin.repository.PlotRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/requests")
public class PlotRequestController {

    @Autowired
    private PlotRequestRepository requestRepository;

    @Autowired
    private PlotRepository plotRepository;

    // Admin view
    @GetMapping
    public String viewRequests(Model model) {
        List<PlotRequest> requests = requestRepository.findAllByOrderByRequestDateDesc();
        model.addAttribute("requests", requests);
        return "requests";
    }

    // Agent form
    @GetMapping("/plot/{plotId}")
    public String showRequestForm(@PathVariable String plotId, Model model, RedirectAttributes redirectAttrs) {
        Plot plot = plotRepository.findById(plotId).orElse(null);
        if (plot == null) {
            redirectAttrs.addFlashAttribute("error", "Plot not found.");
            return "redirect:/plots/available";
        }
        
        PlotRequest request = new PlotRequest();
        request.setPlot(plot);
        
        model.addAttribute("plot", plot);
        model.addAttribute("plotRequest", request);
        return "request-plot";
    }

    @PostMapping("/plot/{plotId}")
    public String submitRequest(@PathVariable String plotId, 
                              @ModelAttribute PlotRequest plotRequest, 
                              RedirectAttributes redirectAttrs) {
        Plot plot = plotRepository.findById(plotId).orElse(null);
        if (plot == null) {
            redirectAttrs.addFlashAttribute("error", "Plot not found.");
            return "redirect:/plots/available";
        }

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        plotRequest.setPlot(plot);
        plotRequest.setAgentUsername(username);
        plotRequest.setStatus(PlotRequest.RequestStatus.PENDING);
        
        requestRepository.save(plotRequest);
        
        redirectAttrs.addFlashAttribute("success", "Plot request submitted successfully!");
        return "redirect:/plots/available";
    }

    // Admin actions
    @PostMapping("/{requestId}/approve")
    public String approveRequest(@PathVariable Long requestId, RedirectAttributes redirectAttrs) {
        PlotRequest request = requestRepository.findById(requestId).orElse(null);
        if (request != null) {
            request.setStatus(PlotRequest.RequestStatus.APPROVED);
            requestRepository.save(request);
            redirectAttrs.addFlashAttribute("success", "Request approved.");
        }
        return "redirect:/requests";
    }

    @PostMapping("/{requestId}/reject")
    public String rejectRequest(@PathVariable Long requestId, RedirectAttributes redirectAttrs) {
        PlotRequest request = requestRepository.findById(requestId).orElse(null);
        if (request != null) {
            request.setStatus(PlotRequest.RequestStatus.REJECTED);
            requestRepository.save(request);
            redirectAttrs.addFlashAttribute("success", "Request rejected.");
        }
        return "redirect:/requests";
    }
}
