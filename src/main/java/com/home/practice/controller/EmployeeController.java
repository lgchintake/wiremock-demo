package com.home.practice.controller;

import com.github.tomakehurst.wiremock.http.HttpHeaders;
import com.github.tomakehurst.wiremock.http.Response;
import com.home.practice.model.Employee;
import com.home.practice.model.NotFound;
import com.home.practice.repository.EmployeeRepository;
import com.home.practice.utils.BaseResponse;
import com.home.practice.utils.CommonUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Objects;

@Component
public class EmployeeController extends BaseResponse {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private EmployeeRepository employeeRepository;

    public Response getEmployeeDetails(HttpHeaders headers, String id) {
        Employee employee = employeeRepository.findById(id);
        if (Objects.isNull(employee)) {
            NotFound notFound = NotFound.builder().errorCode(404).message("Employee not found").build();
            return getResponse(headers, notFound, HttpStatus.BAD_REQUEST);
        } else {
            return getResponse(headers, employee, HttpStatus.OK);

        }
    }

    public Response getAllEmployees(HttpHeaders headers) {
        List<Employee> employeeList = employeeRepository.getAllEmployees();
        return getResponse(headers, employeeList, HttpStatus.OK);
    }

    public Response saveEmployeeDetails(HttpHeaders headers, String requestBody) {
        Employee employee = CommonUtil.convertJsonToObject(requestBody, Employee.class);
        employeeRepository.saveEmployee(employee);
        return getResponse(headers, employee, HttpStatus.CREATED);
    }
}
