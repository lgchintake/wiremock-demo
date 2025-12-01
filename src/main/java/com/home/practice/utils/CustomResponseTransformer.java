package com.home.practice.utils;

import com.github.tomakehurst.wiremock.extension.ResponseTransformerV2;
import com.github.tomakehurst.wiremock.http.HttpHeaders;
import com.github.tomakehurst.wiremock.http.Response;
import com.github.tomakehurst.wiremock.stubbing.ServeEvent;
import com.github.tomakehurst.wiremock.verification.LoggedRequest;
import com.home.practice.controller.EmployeeController;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CustomResponseTransformer implements ResponseTransformerV2 {

    @Autowired
    private EmployeeController employeeController;

    @Override
    public String getName() {
        return "Custom response transformer";
    }

    @Override
    public Response transform(Response response, ServeEvent serveEvent) {
        LoggedRequest request = serveEvent.getRequest();
        HttpHeaders headers = request.getHeaders();
        String url = request.getUrl();
        String method = request.getMethod().getName();
        try {
            if (url.contains("/employee")) {
                int lastSlash = url.lastIndexOf("/");
                String id = url.substring(lastSlash + 1);
                if (method.equalsIgnoreCase("GET")) {
                    if (id.equals("employee"))
                        return employeeController.getAllEmployees(headers);
                    return employeeController.getEmployeeDetails(headers, id);
                } else if (method.equalsIgnoreCase("POST")) {
                    return employeeController.saveEmployeeDetails(headers, request.getBodyAsString());
                }
            }
        } catch (Exception e) {
            return null;
        }
        return null;
    }
}
