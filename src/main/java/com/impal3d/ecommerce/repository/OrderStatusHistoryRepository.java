package com.impal3d.ecommerce.repository;

import com.impal3d.ecommerce.model.OrderStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Interfaz encargada de acceder a la tabla order_status_history
public interface OrderStatusHistoryRepository
        extends JpaRepository<OrderStatusHistory, Integer> {

    // Consultar el historial de un pedido
    List<OrderStatusHistory> findByOrderIdOrderByCreatedAtAsc(Integer orderId);

}