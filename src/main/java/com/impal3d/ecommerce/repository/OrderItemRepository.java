package com.impal3d.ecommerce.repository;

// Importamos la entidad OrderItem
import com.impal3d.ecommerce.model.OrderItem;

// Importamos JpaRepository
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repository: Interactúa con la BD (tabla order_items)
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // Todos los artículos de un pedido
    List<OrderItem> findByOrderId(Long orderId);

}
