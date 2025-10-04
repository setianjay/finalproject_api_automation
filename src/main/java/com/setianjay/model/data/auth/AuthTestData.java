package com.setianjay.model.data.auth;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.setianjay.model.data.ExpectedData;
import com.setianjay.model.data.TestData;
import com.setianjay.model.request.auth.AuthRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthTestData {
    private TestData test;
    private AuthRequest request;
    private ExpectedData expected;

    @Override
    public String toString() {
        return test.getTestType();
    }
}
