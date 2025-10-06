package com.setianjay.scenario.booking;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.setianjay.base.BaseTest;
import com.setianjay.enums.HttpStatus;
import com.setianjay.model.response.booking.BookingResponse;
import com.setianjay.model.response.booking.DetailBookingResponse;
import com.setianjay.service.BookingService;
import com.setianjay.util.JsonUtils;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;

import static org.testng.Assert.*;

public class GetBookingTest extends BaseTest {
    private BookingService bookingService;

    @Override
    protected void customSetupBeforeClass() {
        bookingService = new BookingService();
        bookingService.initialCreateBooking();
    }

    @Override
    protected void customTearDownAfterClass() {
        bookingService.setGlobalBookingResponse(null);
        bookingService = null;
    }

    /*=====================================================================================
     * GET BOOKING
     * =====================================================================================*/
    @Test(priority = 2)
    public void getBookingValidId() throws JsonProcessingException {
        Response response = bookingService.getBookingById(bookingService.getGlobalBookingResponse().getBookingId());
        DetailBookingResponse bookingResponse = JsonUtils.fromJson(response.asString(), DetailBookingResponse.class);

        assertEquals(response.getStatusCode(), HttpStatus.OK.code());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse.getFirstname(), bookingService.getGlobalBookingResponse().getBooking().getFirstname());
    }


    @Test(priority = 3)
    public void getBookingWithParamFirstname() throws JsonProcessingException {
        Response response = bookingService.getBookingByParams(new HashMap<>() {{
            put("firstname", bookingService.getGlobalBookingResponse().getBooking().getFirstname());
        }});

        List<BookingResponse> bookingResponseList = JsonUtils.fromJsonToList(response.asString(), BookingResponse.class);

        assertEquals(response.getStatusCode(), HttpStatus.OK.code());
        assertNotNull(bookingResponseList);
        assertFalse(bookingResponseList.isEmpty());
    }

    @Test(priority = 4)
    public void getBookingWithValidLastname() throws JsonProcessingException {
        Response response = bookingService.getBookingByParams(new HashMap<>() {{
            put("lastname", bookingService.getGlobalBookingResponse().getBooking().getLastname());
        }});
        List<BookingResponse> bookingResponseList = JsonUtils.fromJsonToList(response.asString(), BookingResponse.class);

        assertEquals(response.getStatusCode(), HttpStatus.OK.code());
        assertNotNull(bookingResponseList);
        assertFalse(bookingResponseList.isEmpty());
    }

    @Test(priority = 5)
    public void getBookingWithValidParamFirstnameAndLastname() throws JsonProcessingException {
        Response response = bookingService.getBookingByParams(new HashMap<>() {{
            put("firstname", bookingService.getGlobalBookingResponse().getBooking().getFirstname());
            put("lastname", bookingService.getGlobalBookingResponse().getBooking().getLastname());
        }});
        List<BookingResponse> bookingResponseList = JsonUtils.fromJsonToList(response.asString(), BookingResponse.class);

        assertEquals(response.getStatusCode(), HttpStatus.OK.code());
        assertNotNull(bookingResponseList);
        assertFalse(bookingResponseList.isEmpty());
    }


    @Test(priority = 6)
    public void getBookingWithFirstnameDoesNotExist() throws JsonProcessingException {
        Response response = bookingService.getBookingByParams(new HashMap<>() {{
            put("firstname", "Budul");
        }});

        List<BookingResponse> bookingResponseList = JsonUtils.fromJsonToList(response.asString(), BookingResponse.class);

        assertEquals(response.getStatusCode(), HttpStatus.OK.code());
        assertTrue(bookingResponseList.isEmpty());
    }

    @Test(priority = 7)
    public void getBookingWithLastnameDoesNotExist() throws JsonProcessingException {
        Response response = bookingService.getBookingByParams(new HashMap<>() {{
            put("lastname", "Bedul");
        }});

        List<BookingResponse> bookingResponseList = JsonUtils.fromJsonToList(response.asString(), BookingResponse.class);

        assertEquals(response.getStatusCode(), HttpStatus.OK.code());
        assertTrue(bookingResponseList.isEmpty());
    }

    @Test(priority = 8)
    public void getBookingWithFirstnameAndLastnameDoesNotExist() throws JsonProcessingException {
        Response response = bookingService.getBookingByParams(new HashMap<>() {{
            put("firstname", "Budul");
            put("lastname", "Bedul");
        }});

        List<BookingResponse> bookingResponseList = JsonUtils.fromJsonToList(response.asString(), BookingResponse.class);

        assertEquals(response.getStatusCode(), HttpStatus.OK.code());
        assertTrue(bookingResponseList.isEmpty());
    }

    @Test(priority = 9)
    public void getBookingWithIdDoesNotExist() throws JsonProcessingException {
        Response response = bookingService.getBookingById(123456);
        String bookingResponse = response.asString();

        assertEquals(response.getStatusCode(), HttpStatus.NOT_FOUND.code());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse, HttpStatus.NOT_FOUND.reason());
    }
}
