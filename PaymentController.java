package com.realestate.admin.controller;

import com.realestate.admin.model.Payment;
import com.realestate.admin.model.Plot;
import com.realestate.admin.service.PaymentService;
import com.realestate.admin.service.PlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/plots/{plotId}/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private PlotService plotService;

    @GetMapping
    public String viewPayments(@PathVariable String plotId, Model model) {
        Plot plot = plotService.getPlotById(plotId);
        if (plot == null) {
            return "redirect:/plots";
        }
        
        Payment newPayment = new Payment();
        newPayment.setPaymentDate(LocalDate.now());
        
        model.addAttribute("plot", plot);
        model.addAttribute("payments", paymentService.getPaymentsByPlot(plot));
        model.addAttribute("payment", newPayment);
        return "plot-payments";
    }

    @PostMapping("/add")
    public String addPayment(@PathVariable String plotId, @ModelAttribute Payment payment) {
        Plot plot = plotService.getPlotById(plotId);
        if (plot != null) {
            payment.setPlot(plot);
            paymentService.savePayment(payment);
        }
        return "redirect:/plots/" + plotId + "/payments";
    }
    
    @GetMapping("/delete/{paymentId}")
    public String deletePayment(@PathVariable String plotId, @PathVariable Long paymentId) {
        paymentService.deletePayment(paymentId);
        return "redirect:/plots/" + plotId + "/payments";
    }
}
