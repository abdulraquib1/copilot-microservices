package com.microservice.order;

import com.microservice.order.dto.CreateOrderRequest;
import com.microservice.order.dto.OrderDTO;
import com.microservice.order.model.Order;
import com.microservice.order.repository.OrderRepository;
import com.microservice.order.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    private CreateOrderRequest createOrderRequest;
    private Order order;

    @BeforeEach
    void setUp() {
        createOrderRequest = CreateOrderRequest.builder()
                .customerName("John Doe")
                .customerEmail("john@example.com")
                .totalAmount(new BigDecimal("99.99"))
                .notes("Test order")
                .build();

        order = Order.builder()
                .id(1L)
                .orderNumber("ORD-ABC12345")
                .customerName("John Doe")
                .customerEmail("john@example.com")
                .totalAmount(new BigDecimal("99.99"))
                .status(Order.OrderStatus.PENDING)
                .notes("Test order")
                .build();
    }

    @Test
    void testCreateOrder() {
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        OrderDTO result = orderService.createOrder(createOrderRequest);

        assertNotNull(result);
        assertEquals("John Doe", result.getCustomerName());
        assertEquals("john@example.com", result.getCustomerEmail());
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    void testGetOrderById() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        OrderDTO result = orderService.getOrderById(1L);

        assertNotNull(result);
        assertEquals("John Doe", result.getCustomerName());
        verify(orderRepository, times(1)).findById(1L);
    }

    @Test
    void testGetOrderByNumber() {
        when(orderRepository.findByOrderNumber("ORD-ABC12345")).thenReturn(Optional.of(order));

        OrderDTO result = orderService.getOrderByNumber("ORD-ABC12345");

        assertNotNull(result);
        assertEquals("ORD-ABC12345", result.getOrderNumber());
        verify(orderRepository, times(1)).findByOrderNumber("ORD-ABC12345");
    }

    @Test
    void testDeleteOrder() {
        when(orderRepository.existsById(1L)).thenReturn(true);

        orderService.deleteOrder(1L);

        verify(orderRepository, times(1)).deleteById(1L);
    }
}
