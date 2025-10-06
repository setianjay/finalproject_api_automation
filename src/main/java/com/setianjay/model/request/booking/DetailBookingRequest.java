package com.setianjay.model.request.booking;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DetailBookingRequest {
    @JsonProperty(value = "firstname")
    private String firstname;

    @JsonProperty(value = "lastname")
    private String lastname;

    @JsonProperty(value = "totalprice")
    private Integer totalPrice;

    @JsonProperty(value = "depositpaid")
    private Boolean depositPaid;

    @JsonProperty(value = "bookingdates")
    private DetailBookingDateRequest bookingDate;

    @JsonProperty(value = "additionalneeds")
    private String additionalNeeds;
}
