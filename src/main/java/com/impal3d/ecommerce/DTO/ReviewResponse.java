package com.impal3d.ecommerce.DTO;

import com.impal3d.ecommerce.model.Review;

import java.time.LocalDateTime;

public record ReviewResponse(Integer id,
                             Integer userId,
                             Integer productId,
                             Byte rating,
                             String title,
                             String comment,
                             Boolean approved,
                             LocalDateTime createdAt
) {
    public static ReviewResponse from (Review r) {
        return new ReviewResponse(r.getId(),
                r.getUserId(),
                r.getProductId(),
                r.getRating(),
                r.getTitle(),
                r.getComment(),
                r.getApproved(),
                r.getCreatedAt());
    }
}
