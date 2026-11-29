package com.educandoweb.workshorpcourse.repository;

import com.educandoweb.workshorpcourse.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
