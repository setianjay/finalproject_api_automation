package com.setianjay.scenario.booking;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.setianjay.annotations.TestInformation;
import com.setianjay.base.BaseTest;
import com.setianjay.data.BookingDataProvider;
import com.setianjay.model.data.booking.BookingTestData;
import com.setianjay.model.response.booking.BookingResponse;
import com.setianjay.service.BookingService;
import com.setianjay.util.DateUtil;
import com.setianjay.util.JsonUtils;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.time.LocalDate;

import static org.testng.Assert.*;

public class CreateBookingTest extends BaseTest {
    private BookingService bookingService;

    @Override
    protected void customSetupBeforeClass() {
        bookingService = new BookingService();
    }

    @Override
    protected void customTearDownAfterClass() {
        bookingService = null;
    }

    /*=====================================================================================
     * CREATE BOOKING
     * =====================================================================================*/
    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class, priority = 1)
    @TestInformation(testCase = "Create booking")
    public void createBooking(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.createBooking(bookingTestData.getRequest().getBooking());
        BookingResponse bookingResponse = JsonUtils.fromJson(response.asString(), BookingResponse.class);

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertNotNull(bookingResponse.getBookingId());
        assertEquals(bookingResponse.getBooking().getFirstname(), bookingTestData.getRequest().getBooking().getFirstname());
    }

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class, priority = 2)
    @TestInformation(testCase = "Create booking with zero total price")
    public void createBookingWithZeroTotalPrice(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.createBooking(bookingTestData.getRequest().getBooking());
        BookingResponse bookingResponse = JsonUtils.fromJson(response.asString(), BookingResponse.class);

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertNotNull(bookingResponse.getBookingId());
        assertEquals(bookingResponse.getBooking().getTotalPrice(), bookingTestData.getRequest().getBooking().getTotalPrice());
    }

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class, priority = 3)
    @TestInformation(testCase = "Create booking with booking date greater than one days")
    public void createBookingWithBookingDateGreaterThanOneDays(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.createBooking(bookingTestData.getRequest().getBooking());
        BookingResponse bookingResponse = JsonUtils.fromJson(response.asString(), BookingResponse.class);
        LocalDate startDate = LocalDate.parse(bookingResponse.getBooking().getBookingDate().getCheckInDate());
        LocalDate endDate = LocalDate.parse(bookingResponse.getBooking().getBookingDate().getCheckOutDate());
        Long day = DateUtil.daysBetween(startDate, endDate);

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertNotNull(bookingResponse.getBookingId());
        assertNotNull(day);
        assertTrue(day > 1);
    }

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class, priority = 4)
    @TestInformation(testCase = "Create booking without firstname")
    public void createBookingWithNullFirstname(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.createBooking(bookingTestData.getRequest().getBooking());
        String bookingResponse = response.asString();

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse, bookingTestData.getExpected().getMessage());
    }

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class, priority = 5)
    @TestInformation(testCase = "Create booking without lastname")
    public void createBookingWithNullLastname(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.createBooking(bookingTestData.getRequest().getBooking());
        String bookingResponse = response.asString();

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse, bookingTestData.getExpected().getMessage());
    }

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class, priority = 6)
    @TestInformation(testCase = "Create booking without booking date")
    public void createBookingWithNullBookingDate(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.createBooking(bookingTestData.getRequest().getBooking());
        String bookingResponse = response.asString();

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse, bookingTestData.getExpected().getMessage());
    }
}
