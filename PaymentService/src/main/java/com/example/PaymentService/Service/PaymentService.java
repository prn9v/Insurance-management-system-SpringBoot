package com.example.PaymentService.Service;

import com.example.PaymentService.Entity.Payment;
import com.example.PaymentService.Repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    // MAKE PAYMENT
    public Payment makePayment(Payment payment) {

        payment.setPaymentStatus("PAID");

        payment.setPaymentDate(LocalDateTime.now());

        return repository.save(payment);
    }

    // GET ALL PAYMENTS
    public List<Payment> getAllPayments() {

        return repository.findAll();
    }

    // GET PAYMENT BY ID
    public Payment getPaymentById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    // DELETE PAYMENT
    public String deletePayment(Long id) {

        repository.deleteById(id);

        return "Payment deleted successfully";
    }
}