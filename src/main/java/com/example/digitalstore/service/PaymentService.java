package com.example.digitalstore.service;

import com.example.digitalstore.entity.Order;
import com.example.digitalstore.entity.Payment;
import com.example.digitalstore.enums.OrderStatus;
import com.example.digitalstore.enums.PaymentStatus;
import com.example.digitalstore.repository.OrderRepository;
import com.example.digitalstore.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public Payment payOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Заказ не найден"));

        order.setStatus(OrderStatus.PAID);
        orderRepository.save(order);

        Payment payment = Payment.builder()
                .order(order)
                .amount(order.getTotalPrice())
                .status(PaymentStatus.PAID)
                .paymentDate(LocalDateTime.now())
                .build();

        return paymentRepository.save(payment);
    }
}
