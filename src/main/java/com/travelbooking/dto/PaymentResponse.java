
package com.travelbooking.dto;

import com.travelbooking.entity.Payment;

import java.time.LocalDateTime;

public record PaymentResponse(

    Integer paymentId,

    Integer transactionId,

    String paymentType,

    LocalDateTime paymentDate,

    String status

) {

    public static PaymentResponse from(Payment payment) {

        return new PaymentResponse(
            payment.getPaymentId(),
            payment.getTransactionId(),
            payment.getPaymentType(),
            payment.getPaymentDate(),
            payment.getStatus()
        );
    }

}
