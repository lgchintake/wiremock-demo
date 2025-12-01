package com.home.practice.mock;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@Component("wireMockConfigs")
public class WireMockConfigs {
    @Value("${employee.url.getAll}")
    public String getAllEmployeeUrl;

    @Value("${employee.url.get}")
    public String getEmployeeUrl;

    @Value("${employee.url.save}")
    public String saveEmployeeUrl;
}
