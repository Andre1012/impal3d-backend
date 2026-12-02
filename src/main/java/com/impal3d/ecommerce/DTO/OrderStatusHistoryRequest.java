package com.impal3d.ecommerce.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// DTO para recibir y validar los datos del historial
public record OrderStatusHistoryRequest(

        @NotNull
        @Positive
        Integer orderId,

        @NotNull
        @Positive
        Integer statusId,

        @Positive
        Integer changedBy

) {}
