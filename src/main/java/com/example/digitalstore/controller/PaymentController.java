package com.example.digitalstore.controller;

import com.example.digitalstore.entity.Payment;
import com.example.digitalstore.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay/{orderId}")
    public Payment pay(@PathVariable Long orderId) {
        return paymentService.payOrder(orderId);
    }
}
