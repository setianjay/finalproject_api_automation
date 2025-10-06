package com.setianjay.model.data;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.setianjay.model.data.auth.AuthTestData;
import com.setianjay.model.data.booking.BookingTestData;
import com.setianjay.util.JsonUtils;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.io.InputStream;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AllTestData {
    private AuthTestData[] authTests;
    private BookingTestData[] bookingTests;
    private BookingTestData[] integrationBookingTests;


    // Static method untuk load dari JSON
    public static AllTestData loadFromJson(String jsonFilePath) throws IOException {
        InputStream inputStream = AllTestData.class.getResourceAsStream(jsonFilePath);

        if (inputStream == null) {
            throw new RuntimeException("JSON file not found: " + jsonFilePath);
        }

        return JsonUtils.fromJson(inputStream, AllTestData.class);
    }
}
