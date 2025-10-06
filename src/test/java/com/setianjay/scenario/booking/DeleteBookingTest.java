package com.setianjay.scenario.booking;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.setianjay.annotations.RequireToken;
import com.setianjay.annotations.TestInformation;
import com.setianjay.base.BaseTest;
import com.setianjay.data.BookingDataProvider;
import com.setianjay.model.data.booking.BookingTestData;
import com.setianjay.service.BookingService;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

@RequireToken
public class DeleteBookingTest extends BaseTest {
    private BookingService bookingService;

    @Override
    protected void customSetupBeforeClass() {
        bookingService = new BookingService();
    }

    @Override
    protected void customSetupBeforeMethod() {
        bookingService.initialCreateBooking();
    }

    @Override
    protected void customTearDownAfterMethod() {
        bookingService.setGlobalBookingResponse(null);
    }

    @Override
    protected void customTearDownAfterClass() {
        bookingService = null;
    }

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class)
    @TestInformation(testCase = "Delete booking")
    public void testDeleteBooking(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.deleteBooking(
                bookingService.getGlobalBookingResponse().getBookingId().toString(),
                getTokenAuth()
        );

        String bookingResponse = response.asString();

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse, bookingTestData.getExpected().getMessage());
    }

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class)
    @TestInformation(testCase = "Delete booking with id does not exist")
    public void testDeleteBookingWithIdDoesNotExist(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.deleteBooking(
                bookingTestData.getRequest().getBookingId().toString(),
                getTokenAuth()
        );

        String bookingResponse = response.asString();

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse, bookingTestData.getExpected().getMessage());
    }

    @Test(dataProvider = "bookingTestData", dataProviderClass = BookingDataProvider.class)
    @TestInformation(testCase = "Delete booking without token")
    public void testDeleteBookingWithoutToken(BookingTestData bookingTestData) throws JsonProcessingException {
        Response response = bookingService.deleteBooking(
                bookingService.getGlobalBookingResponse().getBookingId().toString(),
                null
        );
        String bookingResponse = response.asString();

        assertEquals(response.getStatusCode(), bookingTestData.getExpected().getStatusCode());
        assertNotNull(bookingResponse);
        assertEquals(bookingResponse, bookingTestData.getExpected().getMessage());
    }


}
