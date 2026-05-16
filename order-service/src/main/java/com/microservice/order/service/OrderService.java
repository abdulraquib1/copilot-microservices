package com.microservice.order.service;

import com.microservice.order.dto.CreateOrderRequest;
import com.microservice.order.dto.OrderDTO;
import com.microservice.order.exception.ResourceNotFoundException;
import com.microservice.order.model.Order;
import com.microservice.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderDTO createOrder(CreateOrderRequest request) {
        log.info("Creating order for customer: {}", request.getCustomerName());

        Order order = Order.builder()
                .orderNumber(generateOrderNumber())
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .totalAmount(request.getTotalAmount())
                .notes(request.getNotes())
                .build();

        Order savedOrder = orderRepository.save(order);
        log.info("Order created with ID: {} and number: {}", savedOrder.getId(), savedOrder.getOrderNumber());

        return OrderDTO.fromEntity(savedOrder);
    }

    public OrderDTO getOrderById(Long id) {
        log.info("Fetching order with ID: {}", id);

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Order not found with ID: {}", id);
                    return new ResourceNotFoundException("Order not found with ID: " + id);
                });

        return OrderDTO.fromEntity(order);
    }

    public OrderDTO getOrderByNumber(String orderNumber) {
        log.info("Fetching order with number: {}", orderNumber);

        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> {
                    log.error("Order not found with number: {}", orderNumber);
                    return new ResourceNotFoundException("Order not found with number: " + orderNumber);
                });

        return OrderDTO.fromEntity(order);
    }

    public List<OrderDTO> getAllOrders() {
        log.info("Fetching all orders");
        return orderRepository.findAll()
                .stream()
                .map(OrderDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<OrderDTO> getOrdersByCustomerEmail(String email) {
        log.info("Fetching orders for customer: {}", email);
        return orderRepository.findByCustomerEmail(email)
                .stream()
                .map(OrderDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public OrderDTO updateOrder(Long id, CreateOrderRequest request) {
        log.info("Updating order with ID: {}", id);

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));

        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setTotalAmount(request.getTotalAmount());
        order.setNotes(request.getNotes());

        Order updatedOrder = orderRepository.save(order);
        log.info("Order updated with ID: {}", id);

        return OrderDTO.fromEntity(updatedOrder);
    }

    public void deleteOrder(Long id) {
        log.info("Deleting order with ID: {}", id);

        if (!orderRepository.existsById(id)) {
            throw new ResourceNotFoundException("Order not found with ID: " + id);
        }

        orderRepository.deleteById(id);
        log.info("Order deleted with ID: {}", id);
    }

    public OrderDTO updateOrderStatus(Long id, String status) {
        log.info("Updating order status for ID: {} to: {}", id, status);

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));

        try {
            order.setStatus(Order.OrderStatus.valueOf(status.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid order status: " + status);
        }

        Order updatedOrder = orderRepository.save(order);
        return OrderDTO.fromEntity(updatedOrder);
    }

    private String generateOrderNumber() {
        return "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
