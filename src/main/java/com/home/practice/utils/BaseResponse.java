package com.home.practice.utils;

import com.github.tomakehurst.wiremock.http.Response;
import com.github.tomakehurst.wiremock.http.HttpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import tools.jackson.databind.ObjectMapper;

public class BaseResponse {

    @Autowired
    ObjectMapper objectMapper;

    public Response getResponse(HttpHeaders headers, Object requestBody, HttpStatus status){
        return new Response.Builder().configureDelay(null, null, null, null)
                .headers(headers)
                .status(status.value())
                .body(objectMapper.writeValueAsString(requestBody).getBytes())
                .build();
    }
}
