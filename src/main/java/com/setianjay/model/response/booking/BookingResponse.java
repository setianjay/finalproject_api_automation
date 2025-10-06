package com.setianjay.model.response.booking;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.setianjay.model.request.booking.DetailBookingRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BookingResponse {
    @JsonProperty(value = "bookingid")
    private Integer bookingId;

    @JsonProperty(value = "booking")
    private DetailBookingResponse booking;
}
