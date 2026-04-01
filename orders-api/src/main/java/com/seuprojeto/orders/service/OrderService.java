/*package com.seuprojeto.orders.service;

import com.seuprojeto.orders.entity.Order;
import com.seuprojeto.orders.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order create(Order order) {
        return repository.save(order);
    }
    
    //Listar pedidos
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}
*/

package com.seuprojeto.orders.service;

import com.seuprojeto.orders.dto.CreateOrderRequest;
import com.seuprojeto.orders.enums.OrderStatus;
import com.seuprojeto.orders.entity.Order;
import com.seuprojeto.orders.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityNotFoundException;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Order> findAll() {
        return repository.findAll();
    }

    public Optional<Order> findById(Long id) {
        return repository.findById(id);
    }

    public Order create(CreateOrderRequest request) {
        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setAddress(request.getAddress());
        return repository.save(order);
    }


public Order updateStatus(Long id, OrderStatus newStatus) {
    Order order = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado"));

    validateStatusTransition(order.getStatus(), newStatus);

    order.setStatus(newStatus);
    return repository.save(order);
}

private void validateStatusTransition(OrderStatus current, OrderStatus next) {

    // não pode alterar depois de entregue
    if (current == OrderStatus.DELIVERED) {
        throw new RuntimeException("Pedido já entregue não pode ser alterado");
    }

    // não pode retroceder
    if (current == OrderStatus.SHIPPED && next == OrderStatus.PROCESSING) {
        throw new RuntimeException("Status não pode retroceder");
    }

    if (current == OrderStatus.PROCESSING && next == OrderStatus.CREATED) {
        throw new RuntimeException("Status não pode retroceder");
    }

    // fluxo válido
    switch (current) {
        case CREATED:
            if (next != OrderStatus.PROCESSING && next != OrderStatus.CANCELED) {
                throw new RuntimeException("Transição inválida");
            }
            break;

        case PROCESSING:
            if (next != OrderStatus.SHIPPED && next != OrderStatus.CANCELED) {
                throw new RuntimeException("Transição inválida");
            }
            break;

        case SHIPPED:
            if (next != OrderStatus.DELIVERED && next != OrderStatus.CANCELED) {
                throw new RuntimeException("Transição inválida");
            }
            break;

        default:
            throw new RuntimeException("Transição não permitida");
    }
}
}
