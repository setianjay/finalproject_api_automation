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
public class DetailBookingDateRequest {
    @JsonProperty(value = "checkin")
    private String checkInDate;

    @JsonProperty(value = "checkout")
    private String checkOutDate;
}
