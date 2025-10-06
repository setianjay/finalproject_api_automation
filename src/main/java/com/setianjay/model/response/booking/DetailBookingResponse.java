package com.setianjay.model.response.booking;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.setianjay.model.request.booking.DetailBookingDateRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DetailBookingResponse {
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
