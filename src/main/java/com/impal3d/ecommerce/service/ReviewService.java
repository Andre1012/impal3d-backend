package com.impal3d.ecommerce.service;

import com.impal3d.ecommerce.DTO.ReviewRequest;
import com.impal3d.ecommerce.DTO.ReviewResponse;
import com.impal3d.ecommerce.exception.ReviewNotFoundException;
import com.impal3d.ecommerce.model.Review;
import com.impal3d.ecommerce.repository.ReviewRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {
    private final ReviewRepository repository;

    public ReviewService(ReviewRepository repository){
        this.repository = repository;
    }

    public List<ReviewResponse> findAll(){
        return repository.findAll().stream().map(ReviewResponse::from).toList();
    }

    // Metodo que muestra reseñas por id
    public ReviewResponse findId(Integer id){
        return ReviewResponse.from(require(id));
    }

    // Metodo que valida la existencia de una reseña por id
    private Review require(Integer id){
        return repository.findById(id).orElseThrow(() -> new ReviewNotFoundException(id));
    }

    // Registrar reseña -> Metodo create
    @Transactional
    public ReviewResponse create(ReviewRequest r){
        Review rev = new Review();
        apply(rev, r);
        return ReviewResponse.from(repository.save(rev));
    }

    // Actualizar un producto -> Metodo update
    @Transactional
    public ReviewResponse update(Integer id, ReviewRequest r){
        Review rev = require(id);
        apply(rev, r);
        return ReviewResponse.from(repository.save(rev));
    }

    // Eliminar
    @Transactional
    public void delete(Integer id){
        repository.delete(require(id));
    }


    private void apply(Review rev, ReviewRequest r){
        rev.setUserId(r.userId());
        rev.setProductId(r.productId());
        rev.setRating(r.rating());
        rev.setTitle(r.title());
        rev.setComment(r.comment());
    }
}
