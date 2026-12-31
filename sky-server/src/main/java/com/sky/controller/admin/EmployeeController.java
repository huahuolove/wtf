package com.sky.controller.admin;

import com.sky.constant.JwtClaimsConstant;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.properties.JwtProperties;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.EmployeeService;
import com.sky.utils.JwtUtil;
import com.sky.vo.EmployeeLoginVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 员工管理
 */
@RestController
@RequestMapping("/admin/employee")
@Slf4j
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 登录
     *
     * @param employeeLoginDTO
     * @return
     */
    @ApiOperation("员工登录")
    @PostMapping("/login")
    public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
        log.info("员工登录：{}", employeeLoginDTO);

        Employee employee = employeeService.login(employeeLoginDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, employee.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        EmployeeLoginVO employeeLoginVO = EmployeeLoginVO.builder()
                .id(employee.getId())
                .userName(employee.getUsername())
                .name(employee.getName())
                .token(token)
                .build();

        return Result.success(employeeLoginVO);
    }


    /**
     * add employee
     *
     * @param employeeDTO employee data trans obj
     * @return
     */
    @ApiOperation("add employee")
    @PostMapping
    public Result addEmployee(@RequestBody EmployeeDTO employeeDTO) {
        log.info("Add employee : {}", employeeDTO);

        employeeService.addEmployee(employeeDTO);
        return Result.success();
    }

    /**
     * Pagination query employees
     *
     * @param employeePageQueryDTO
     * @return
     */
    @ApiOperation("Pagination query employees")
    @GetMapping("/page")
    public Result<PageResult> pageQuery(EmployeePageQueryDTO employeePageQueryDTO) {
        log.info("Query employee, current page = {}, pageSize = {}", employeePageQueryDTO.getPage(), employeePageQueryDTO.getPageSize());

        PageResult pageResult = employeeService.pageQuery(employeePageQueryDTO);


        return Result.success(pageResult);
    }


    /**
     * Set employees account status
     * <p></p>
     * 0 == Disable
     * 1 == Enable
     *
     * @param status
     * @param id
     * @return
     */
    @ApiOperation("Set designate account status")
    @PostMapping("/status/{status}")
    public Result setAccountStatus(@PathVariable Integer status, Long id) {
        log.info("Set id = {} account is {}, status = {}", id, status == 1 ? "Enable" : "Disable", status);

        employeeService.setAccountStatus(status, id);


        return Result.success();
    }


    /**
     * Query info from employee by id
     *
     * @param id
     * @return
     */
    @ApiOperation("Query employee info by id")
    @GetMapping("/{id}")
    public Result<Employee> doQueryEmployeeById(@PathVariable Long id) {

        Employee employee = employeeService.employeeQueryById(id);

        return Result.success(employee);
    }


    /**
     * Set employee account info
     *
     * @param employeeDTO
     * @return
     */
    @ApiOperation("Set employee account info")
    @PutMapping
    public Result setAccountInfo(@RequestBody EmployeeDTO employeeDTO) {
        log.info("Set employee account info {}", employeeDTO);
        employeeService.setAccountInfo(employeeDTO);
        return Result.success();
    }


    /**
     * 退出
     *
     * @return
     */
    @ApiOperation("员工退出登录")
    @PostMapping("/logout")
    public Result<String> logout() {
        return Result.success();
    }

}
