package com.example.demo.Repo;

import com.example.demo.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Fetch user + cart + cart items + products in ONE query (avoids N+1)
    @Query("""
        SELECT DISTINCT u FROM User u
        LEFT JOIN FETCH u.cart c
        LEFT JOIN FETCH c.items i
        LEFT JOIN FETCH i.product
        WHERE u.id = :id
        """)
    Optional<User> findByIdWithCartAndProducts(@Param("id") Long id);

    // Fetch user + all payments
    @Query("""
        SELECT u FROM User u
        LEFT JOIN FETCH u.payments
        WHERE u.id = :id
        """)
    Optional<User> findByIdWithPayments(@Param("id") Long id);

    // Full graph: user + cart + payments (use carefully — can be large)
    @Query("""
        SELECT DISTINCT u FROM User u
        LEFT JOIN FETCH u.cart c
        LEFT JOIN FETCH c.items i
        LEFT JOIN FETCH i.product
        LEFT JOIN FETCH u.payments
        WHERE u.id = :id
        """)
    Optional<User> findFullGraph(@Param("id") Long id);
}
