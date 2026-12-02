package com.educandoweb.workshorpcourse.repository;

import com.educandoweb.workshorpcourse.model.Order;
import com.educandoweb.workshorpcourse.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
