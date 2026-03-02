package com.realestate.admin.controller;

import com.realestate.admin.model.Agent;
import com.realestate.admin.service.AgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AgentController {

    @Autowired
    private AgentService agentService;

    @GetMapping("/agents")
    public String listAgents(Model model, @RequestParam(required = false) Long id) {
        model.addAttribute("agents", agentService.getAllAgents());
        if (id != null) {
            model.addAttribute("agent", agentService.getAgentById(id));
            model.addAttribute("isEdit", true);
        } else {
            model.addAttribute("agent", new Agent());
            model.addAttribute("isEdit", false);
        }
        return "agents";
    }

    @PostMapping("/agents/save")
    public String saveAgent(@ModelAttribute Agent agent) {
        agentService.saveAgent(agent);
        return "redirect:/agents";
    }

    @GetMapping("/agents/delete")
    public String deleteAgent(@RequestParam Long id) {
        agentService.deleteAgent(id);
        return "redirect:/agents";
    }
}
