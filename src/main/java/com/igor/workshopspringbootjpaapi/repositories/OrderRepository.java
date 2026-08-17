package com.igor.workshopspringbootjpaapi.repositories;

import com.igor.workshopspringbootjpaapi.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long > {
}
