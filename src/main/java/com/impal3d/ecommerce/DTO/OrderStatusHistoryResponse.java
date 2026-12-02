package com.impal3d.ecommerce.DTO;

import com.impal3d.ecommerce.model.OrderStatusHistory;
import java.time.LocalDateTime;

public record OrderStatusHistoryResponse(

        Integer id,
        Integer orderId,
        Integer statusId,
        Integer changedBy,
        LocalDateTime createdAt

) {

    // Conversion de la entidad OrderStatusHistory en DTO Response
    public static OrderStatusHistoryResponse from(OrderStatusHistory h) {

        return new OrderStatusHistoryResponse(
                h.getId(),
                h.getOrderId(),
                h.getStatusId(),
                h.getChangedBy(),
                h.getCreatedAt()
        );
    }

}
