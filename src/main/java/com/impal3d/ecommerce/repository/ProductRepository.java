
package com.impal3d.ecommerce.repository;

// Importamos la entidad Product
import com.impal3d.ecommerce.model.Product;

// Importamos JpaRepository
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repository: Interactúa con la BD
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCase(String name);

}
