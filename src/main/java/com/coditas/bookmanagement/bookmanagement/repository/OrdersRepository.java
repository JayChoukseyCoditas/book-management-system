package com.coditas.bookmanagement.bookmanagement.repository;

import com.coditas.bookmanagement.bookmanagement.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, Long> {
}
