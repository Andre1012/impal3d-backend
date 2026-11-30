package com.impal3d.ecommerce.DTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ReviewRequest(
    @NotNull Integer userId,
    @NotNull Integer productId,
    @NotNull @Min(1) @Max(5) Byte rating,
    @Size(max = 100) String title,
    String comment
){}
