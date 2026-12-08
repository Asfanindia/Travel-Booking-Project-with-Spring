package com.travelbooking.controller;

import com.travelbooking.dto.PaymentRequest;
import com.travelbooking.dto.PaymentResponse;
import com.travelbooking.dto.PaymentStatusRequest;
import com.travelbooking.entity.Payment;
import com.travelbooking.repository.PaymentRepository;

import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentRepository paymentRepository;

    public PaymentController(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // POST membuat payment baru
    @PostMapping
    @Transactional
    public PaymentResponse createPayment(
            @RequestBody PaymentRequest request) {

        Integer newId = paymentRepository.findMaxPaymentId() + 1;

        Payment payment = new Payment();
        payment.setPaymentId(newId);
        payment.setTransactionId(request.transactionId());
        payment.setPaymentType(request.paymentType());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setStatus(request.status());

        Payment savedPayment = paymentRepository.save(payment);

        return PaymentResponse.from(savedPayment);
    }

    // GET payment berdasarkan ID
    @GetMapping("/{id}")
public PaymentResponse getPaymentById(@PathVariable("id") Integer id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Payment not found"
                ));

        return PaymentResponse.from(payment);
    }

    // PUT mengubah status payment
    @PutMapping("/{id}/status")
    @Transactional
    public PaymentResponse updatePaymentStatus(
            @PathVariable Integer id,
            @RequestBody PaymentStatusRequest request) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Payment not found"
                ));

        payment.setStatus(request.status());

        Payment updatedPayment = paymentRepository.save(payment);

        return PaymentResponse.from(updatedPayment);
    }
}