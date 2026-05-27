package com.example.PaymentService.Controller;

import com.example.PaymentService.Entity.Payment;
import com.example.PaymentService.Service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    // MAKE PAYMENT
    @PostMapping
    public Payment makePayment(@RequestBody Payment payment) {

        return service.makePayment(payment);
    }

    // GET ALL PAYMENTS
    @GetMapping
    public List<Payment> getAllPayments() {

        return service.getAllPayments();
    }

    // GET PAYMENT BY ID
    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id) {

        return service.getPaymentById(id);
    }

    // DELETE PAYMENT
    @DeleteMapping("/{id}")
    public String deletePayment(@PathVariable Long id) {

        return service.deletePayment(id);
    }
}