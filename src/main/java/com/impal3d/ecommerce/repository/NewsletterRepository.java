package com.impal3d.ecommerce.repository;

import com.impal3d.ecommerce.model.Newsletter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsletterRepository extends JpaRepository<Newsletter, Integer>{
}
