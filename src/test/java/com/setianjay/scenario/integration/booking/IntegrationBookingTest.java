package com.setianjay.scenario.integration.booking;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.setianjay.annotations.RequireToken;
import com.setianjay.annotations.TestInformation;
import com.setianjay.base.BaseTest;
import com.setianjay.data.IntegrationBookingDataProvider;
import com.setianjay.model.data.booking.BookingTestData;
import com.setianjay.model.request.booking.DetailBookingRequest;
import com.setianjay.model.response.booking.BookingResponse;
import com.setianjay.model.response.booking.DetailBookingResponse;
import com.setianjay.service.BookingService;
import com.setianjay.util.JsonUtils;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

@RequireToken
public class IntegrationBookingTest extends BaseTest {
    private BookingService bookingService;

    @Override
    protected void customSetupBeforeClass() {
        bookingService = new BookingService();
    }

    @Override
    protected void customTearDownAfterClass() {
        bookingService = null;
    }

    private BookingResponse createBooking(BookingTestData bookingTestData) throws JsonProcessingException {
        Response createResponse = bookingService.createBooking(bookingTestData.getRequest().getBooking());

        return JsonUtils.fromJson(createResponse.asString(), BookingResponse.class);
    }


    @Test(dataProvider = "integrationBookingData", dataProviderClass = IntegrationBookingDataProvider.class)
    @TestInformation(testCase = "Create and get booking")
    public void createAndGetBooking(BookingTestData bookingTestData) throws JsonProcessingException {
        // Create booking
        BookingResponse createBookingResponse = createBooking(bookingTestData);


        // Get Booking by Id
        Response getResponse = bookingService.getBookingById(createBookingResponse.getBookingId());
        DetailBookingResponse getDetailBookingResponse = JsonUtils.fromJson(getResponse.asString(), DetailBookingResponse.class);

        assertEquals(getResponse.statusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(getDetailBookingResponse);
        assertEquals(getDetailBookingResponse, createBookingResponse.getBooking());
    }

    @Test(dataProvider = "integrationBookingData", dataProviderClass = IntegrationBookingDataProvider.class)
    @TestInformation(testCase = "Create and update partial booking")
    public void createAndUpdatePartialBooking(BookingTestData bookingTestData) throws JsonProcessingException {
        // Create booking
        BookingResponse createBookingResponse = createBooking(bookingTestData);

        // Update partial booking
        Response updateResponse = bookingService.updatePartialBooking(
                new DetailBookingRequest(null, "Mak Ebah", null, null, null, null),
                createBookingResponse.getBookingId(),
                getTokenAuth());
        DetailBookingResponse updateBookingResponse = JsonUtils.fromJson(updateResponse.asString(), DetailBookingResponse.class);
        assertEquals(updateResponse.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(updateBookingResponse);
        assertNotEquals(updateBookingResponse.getLastname(), createBookingResponse.getBooking().getLastname());

    }

    @Test(dataProvider = "integrationBookingData", dataProviderClass = IntegrationBookingDataProvider.class)
    @TestInformation(testCase = "Create and delete booking")
    public void createUpdateAndDeleteBooking(BookingTestData bookingTestData) throws JsonProcessingException {
        // Create booking
        BookingResponse createBookingResponse = createBooking(bookingTestData);

        // Delete Booking
        Response response = bookingService.deleteBooking(createBookingResponse.getBookingId().toString(), getTokenAuth());
        String deleteBookingResponse = response.asString();
        assertEquals(response.statusCode(), bookingTestData.getExpected().getStatusCode());
        assertEquals(deleteBookingResponse, bookingTestData.getExpected().getMessage());

    }
}
