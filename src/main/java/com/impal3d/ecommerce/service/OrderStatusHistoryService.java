package com.impal3d.ecommerce.service;

import com.impal3d.ecommerce.DTO.OrderStatusHistoryRequest;
import com.impal3d.ecommerce.DTO.OrderStatusHistoryResponse;
import com.impal3d.ecommerce.model.OrderStatusHistory;
import com.impal3d.ecommerce.repository.OrderStatusHistoryRepository;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

@Service
public class OrderStatusHistoryService {

    private final OrderStatusHistoryRepository repository;

    // Inyección de dependencias mediante el constructor
    public OrderStatusHistoryService(OrderStatusHistoryRepository repository) {

        this.repository = repository;
    }


    // Consultar todos los registros
    public List<OrderStatusHistoryResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(OrderStatusHistoryResponse::from)
                .toList();
    }


    // Consultar un registro por su ID
    public OrderStatusHistoryResponse findId(Integer id) {

        return OrderStatusHistoryResponse.from(require(id));
    }


    // Consultar el historial completo de un pedido
    public List<OrderStatusHistoryResponse> findByOrderId(
            Integer orderId) {

        return repository
                .findByOrderIdOrderByCreatedAtAsc(orderId)
                .stream()
                .map(OrderStatusHistoryResponse::from)
                .toList();
    }


    // Comprobar que el registro exista
    private OrderStatusHistory require(Integer id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro de historial no encontrado: " + id));
    }


    // Registrar un nuevo cambio de estado
    @Transactional
    public OrderStatusHistoryResponse create(
            OrderStatusHistoryRequest r) {

        OrderStatusHistory h = new OrderStatusHistory();

        apply(h, r);

        try {

            return OrderStatusHistoryResponse.from(repository.saveAndFlush(h));

        } catch (DataIntegrityViolationException e) {

            throw new ResponseStatusException(HttpStatus.CONFLICT, "No se pudo registrar el historial. " + "Verifica los identificadores y las "
                    + "restricciones de la base de datos.", e);
        }
    }


    // Transferir los datos del DTO a la entidad
    private void apply(OrderStatusHistory h, OrderStatusHistoryRequest r) {

        h.setOrderId(r.orderId());
        h.setStatusId(r.statusId());
        h.setChangedBy(r.changedBy());
    }

}
