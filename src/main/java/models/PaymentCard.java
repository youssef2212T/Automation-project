package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record PaymentCard(String nameOnCard, String cardNumber, String cvc,
                          String expiryMonth, String expiryYear) {
}
