package com.setianjay.model.data.booking;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.setianjay.model.data.ExpectedData;
import com.setianjay.model.data.TestData;
import com.setianjay.model.request.booking.BookingRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BookingTestData {
    private TestData test;
    private BookingRequest request;
    private ExpectedData expected;

    @Override
    public String toString() {
        return test.getTestType();
    }
}
