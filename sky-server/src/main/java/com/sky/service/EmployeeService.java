package com.sky.service;

import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.result.PageResult;

public interface EmployeeService {

    /**
     * 员工登录
     * @param employeeLoginDTO
     * @return
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);


    /**
     * add employee
     *
     * @param employeeDTO
     */
    void addEmployee(EmployeeDTO employeeDTO);


    /**
     * Pagination query employees
     *
     * @param employeePageQueryDTO
     */
    PageResult pageQuery(EmployeePageQueryDTO employeePageQueryDTO);


    /**
     * Set employees account status
     *
     * @param status
     */
    void setAccountStatus(Integer status,Long id);


    /**
     * Query info from employee by id
     *
     * @param id
     * @return
     */
    Employee employeeQueryById(Long id);

    /**
     * Set employee account info
     */
    void setAccountInfo(EmployeeDTO employeeDTO);
}
