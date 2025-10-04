package com.setianjay.base;

import com.setianjay.annotations.TestInformation;
import com.setianjay.config.manager.DotEnvManager;
import com.setianjay.model.data.AllTestData;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public abstract class BaseDataProvider {
    protected static final AllTestData allTestData;

    static {
        try {
            allTestData = AllTestData.loadFromJson(DotEnvManager.get(DotEnvManager.DATA_PATH));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Generic method untuk filter test data berdasarkan testCase dari annotation
     *
     * @param <T> Type of test data
     * @param method Test method yang memiliki @TestCase annotation
     * @param dataArrayGetter Function untuk get array dari allTestData
     * @param testCaseExtractor Function untuk extract testCase dari test data
     * @return Iterator of filtered test data
     */
    protected static <T> Iterator<T> getTestDataByTestCase(
            Method method,
            Function<AllTestData, T[]> dataArrayGetter,
            Function<T, String> testCaseExtractor) {

        // Get testCase from annotation
        String testCase = method.getAnnotation(TestInformation.class).testCase();

        // Get data array and filter
        T[] dataArray = dataArrayGetter.apply(allTestData);

        return Stream.of(dataArray)
                .filter(data -> testCaseExtractor.apply(data).equals(testCase))
                .iterator();
    }

    /**
     * Generic method dengan custom filter
     *
     * @param <T>             Type of test data
     * @param dataArrayGetter Function untuk get array dari allTestData
     * @param filter          Custom predicate untuk filtering
     * @return Iterator of filtered test data
     */
    protected static <T> Iterator<T> getTestData(
            Function<AllTestData, T[]> dataArrayGetter,
            Predicate<T> filter) {

        T[] dataArray = dataArrayGetter.apply(allTestData);

        return Stream.of(dataArray)
                .filter(filter)
                .iterator();
    }

    /**
     * Get all test data tanpa filter
     *
     * @param <T>             Type of test data
     * @param dataArrayGetter Function untuk get array dari allTestData
     * @return Iterator of all test data
     */
    protected static <T> Iterator<T> getAllTestData(
            Function<AllTestData, T[]> dataArrayGetter) {

        T[] dataArray = dataArrayGetter.apply(allTestData);

        return Stream.of(dataArray).iterator();
    }
}

