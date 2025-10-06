package com.setianjay.scenario.booking;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.setianjay.annotations.RequireToken;
import com.setianjay.annotations.TestInformation;
import com.setianjay.base.BaseTest;
import com.setianjay.data.BookingDataProvider;
import com.setianjay.model.data.booking.BookingTestData;
import com.setianjay.model.response.booking.DetailBookingResponse;
import com.setianjay.service.BookingService;
import com.setianjay.util.JsonUtils;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

@RequireToken
public class UpdateBookingTest extends BaseTest {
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

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class)
    @TestInformation(testCase = "Update booking")
    public void updateBooking(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.updateBooking(
                bookingTestData.getRequest().getBooking(),
                bookingService.getGlobalBookingResponse().getBookingId(),
                getTokenAuth()
        );

        DetailBookingResponse bookingResponse = JsonUtils.fromJson(response.asString(), DetailBookingResponse.class);

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse.getFirstname(), bookingTestData.getRequest().getBooking().getFirstname());
    }

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class)
    @TestInformation(testCase = "Update booking with id does not exist")
    public void updateBookingWithIdDoesNotExist(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.updateBooking(
                bookingTestData.getRequest().getBooking(),
                bookingTestData.getRequest().getBookingId(),
                getTokenAuth()
        );

        String bookingResponse = response.asString();

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse, bookingTestData.getExpected().getMessage());
    }

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class)
    @TestInformation(testCase = "Update booking without token")
    public void updateBookingWithoutToken(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.updateBooking(
                bookingTestData.getRequest().getBooking(),
                bookingService.getGlobalBookingResponse().getBookingId(),
                null
        );
        String bookingResponse = response.asString();

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse, bookingTestData.getExpected().getMessage());

    }

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class)
    @TestInformation(testCase = "Update booking with null firstname")
    public void updateBookingWithNullFirstname(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.updateBooking(
                bookingTestData.getRequest().getBooking(),
                bookingService.getGlobalBookingResponse().getBookingId(),
                getTokenAuth()
        );

        String bookingResponse = response.asString();

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse, bookingTestData.getExpected().getMessage());
    }
}
