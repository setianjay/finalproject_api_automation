package com.setianjay.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.setianjay.base.BaseService;
import com.setianjay.enums.HttpMethod;
import com.setianjay.model.request.booking.DetailBookingDateRequest;
import com.setianjay.model.request.booking.DetailBookingRequest;
import com.setianjay.model.response.booking.BookingResponse;
import com.setianjay.util.JsonUtils;
import io.restassured.response.Response;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class BookingService extends BaseService {
    private final String DIR_PATH = "/booking";
    private BookingResponse globalBookingResponse;


    public void initialCreateBooking() {
        DetailBookingRequest bookingRequest = new DetailBookingRequest("Bakso", "Munjul", 60000, true, new DetailBookingDateRequest("2025-10-12", "2025-10-12"), "Food");

        try {
            Response response = createBooking(bookingRequest);
            BookingResponse bookingResponse = JsonUtils.fromJson(response.asString(), BookingResponse.class);

            setGlobalBookingResponse(bookingResponse);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public Response getAllBooking() throws JsonProcessingException {
        return execute(HttpMethod.GET, DIR_PATH, null, null, null, null, null);
    }

    public Response getBookingById(Integer id) throws JsonProcessingException {
        return execute(HttpMethod.GET, DIR_PATH + "/" + id.toString(), null, null, null, null, null);
    }

    public Response getBookingByParams(Map<String, Object> queryParams) throws JsonProcessingException {
        return execute(HttpMethod.GET, DIR_PATH, null, null, queryParams, null, null);
    }

    public Response createBooking(DetailBookingRequest detailBookingRequest) throws JsonProcessingException {
        return execute(HttpMethod.POST, DIR_PATH, detailBookingRequest, null, null, null, null);
    }

    public Response updateBooking(DetailBookingRequest detailBookingRequest, Integer id, String token) throws JsonProcessingException {
        return execute(HttpMethod.PUT, DIR_PATH + "/" + id.toString(), detailBookingRequest, null, null, null, token);
    }

    public Response updatePartialBooking(DetailBookingRequest detailBookingRequest, Integer id, String token) throws JsonProcessingException {
        return execute(HttpMethod.PATCH, DIR_PATH + "/" + id.toString(), detailBookingRequest, null, null, null, token);
    }

    public Response deleteBooking(String id, String token) throws JsonProcessingException {
        return execute(HttpMethod.DELETE, DIR_PATH + "/" + id, null, null, null, null, token);
    }
}
