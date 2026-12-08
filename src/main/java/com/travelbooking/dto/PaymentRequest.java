
package com.travelbooking.dto;

public record PaymentRequest(

    Integer transactionId,

    String paymentType,

    String status

) {
}
