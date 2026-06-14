package com.basketballmanager.payment.repository;

import com.basketballmanager.payment.domain.Payment;
import com.basketballmanager.payment.domain.PaymentStatus;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Payment persistence gateway.
 */
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Page<Payment> findAllByOrderByPaymentDateDesc(Pageable pageable);

    List<Payment> findByStudentIdOrderByPaymentDateDesc(Long studentId);

    @Query("select coalesce(sum(p.amount), 0) from Payment p where p.status = :status")
    BigDecimal sumByStatus(@Param("status") PaymentStatus status);
}
