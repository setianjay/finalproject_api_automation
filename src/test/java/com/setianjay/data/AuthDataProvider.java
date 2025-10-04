package com.setianjay.data;

import com.setianjay.base.BaseDataProvider;
import com.setianjay.model.data.AllTestData;
import com.setianjay.model.data.auth.AuthTestData;
import org.testng.annotations.DataProvider;

import java.lang.reflect.Method;
import java.util.Iterator;

public class AuthDataProvider extends BaseDataProvider {

    @DataProvider(name = "authTestData")
    public static Iterator<AuthTestData> getData(Method testMethod) {
        return getTestDataByTestCase(
                testMethod,
                AllTestData::getAuthTests,
                data -> data.getTest().getTestCase()
        );
    }
}
