package com.home.practice.repository;

import com.home.practice.model.Employee;
import com.home.practice.utils.CommonUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.concurrent.ConcurrentMapCache;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class EmployeeRepository {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CacheManager cacheManager;

    private final Map<String, String> employeeDb = new HashMap<>();

    @Cacheable("employeeCache")
    public Employee findById(String id) {
        String data = employeeDb.get(id);
        if (Objects.nonNull(data)) {
            return CommonUtil.convertJsonToObject(data, Employee.class);
        }
        return null;
    }

    public List<Employee> getAllEmployees() {
        Cache cache = cacheManager.getCache("employeeCache");
        if (cache instanceof ConcurrentMapCache) {
            ConcurrentMapCache concurrentMapCache = (ConcurrentMapCache) cache;
            Map<Object, Object> nativeCache = concurrentMapCache.getNativeCache();

            nativeCache.forEach((key, value) -> {
                System.out.println("Key: " + key + ", Value: " + value);
            });
        } else {
            System.out.println("Cache is not a ConcurrentMapCache");
        }
        return employeeDb.values().stream().map(data -> CommonUtil.convertJsonToObject(data, Employee.class)).collect(Collectors.toList());
    }

    @CachePut(value = "employeeCache", key = "#id")
    public String updateEmployee(String id, String employee) {
        employeeDb.put(id, employee);
        return employee;
    }

    @CacheEvict(value = "employeeCache", key = "#id")
    public void deleteEmployee(String id) {
        employeeDb.remove(id);
    }

    @CachePut(value = "employeeCache")
    public void saveEmployee(Employee employee) {
        String id = CommonUtil.generateId();
        employee.setId(id);
        employeeDb.put(id, objectMapper.writeValueAsString(employee));
    }
}

