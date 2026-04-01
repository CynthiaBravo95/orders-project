package com.seuprojeto.orders.repository;

import com.seuprojeto.orders.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
	// JpaRepository já traz todos métodos de CRUD: save, findAll, findById, deleteById
}
