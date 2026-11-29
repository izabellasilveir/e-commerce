package com.training.e_commerce.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.training.e_commerce.beans.Order;

@Repository 
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("""
        SELECT o
        FROM Order o
        JOIN FETCH o.customer
        JOIN FETCH o.items
        WHERE o.customer.id = :customerId
    """)
    List<Order> findOrdersWithItems(Long customerId);

   @EntityGraph (attributePaths = {"customer", "items"})
    Slice<Order> findByCustomerId(
        Long customerId,
        Pageable pageable
    );

}
