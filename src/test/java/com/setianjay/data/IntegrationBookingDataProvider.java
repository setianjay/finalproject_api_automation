package com.setianjay.data;

import com.setianjay.base.BaseDataProvider;
import com.setianjay.model.data.AllTestData;
import com.setianjay.model.data.booking.BookingTestData;
import org.testng.annotations.DataProvider;

import java.lang.reflect.Method;
import java.util.Iterator;

public class IntegrationBookingDataProvider extends BaseDataProvider {

    @DataProvider(name = "integrationBookingData")
    public static Iterator<BookingTestData> getData(Method testMethod) {
        return getTestDataByTestCase(
                testMethod,
                AllTestData::getIntegrationBookingTests,
                data -> data.getTest().getTestCase()
        );
    }
}
