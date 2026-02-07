package com.vanguard.order_service.service;

import com.vanguard.order_service.dto.ProductResponse;
import com.vanguard.order_service.dto.UserResponse;
import com.vanguard.order_service.models.Order;
import com.vanguard.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserClient userClient;
    private final ProductClient productClient;

    public Order placeOrder(Long userId, Long productId, Integer qty) {

        // Feign call → User Service
        UserResponse user = userClient.getUserById(userId);

        // Feign call → Product Service
        ProductResponse product = productClient.getProductById(productId);

        double totalPrice = product.getPrice() * qty;

        Order order = new Order();
        order.setUserId(user.getId());
        order.setProductId(product.getId());
        order.setQuantity(qty);
        order.setTotalPrice(totalPrice);

        return orderRepository.save(order);
    }
}
