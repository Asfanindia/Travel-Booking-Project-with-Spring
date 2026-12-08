
package com.travelbooking.repository;
import com.travelbooking.entity.Payment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    @Query("SELECT COALESCE(MAX(p.paymentId), 0) FROM Payment p")
    Integer findMaxPaymentId();

}
