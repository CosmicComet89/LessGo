package com.example.demo.Repo;

import com.example.demo.Enum.PaymentStatus;
import com.example.demo.Model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByUserId(Long userId);

    @Query("""
        SELECT p FROM Payment p
        WHERE p.user.id = :userId
          AND p.status = :status
        ORDER BY p.id DESC
        """)
    List<Payment> findByUserIdAndStatus(
            @Param("userId") Long userId,
            @Param("status") PaymentStatus status
    );
}