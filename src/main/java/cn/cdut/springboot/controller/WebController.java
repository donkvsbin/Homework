package cn.cdut.springboot.controller;

//import cn.cdut.springboot.exception.CustomExcpetion;
import cn.cdut.springboot.common.Result;
import cn.cdut.springboot.entity.Account;
import cn.cdut.springboot.entity.Employee;
import cn.cdut.springboot.service.AdminService;
import cn.cdut.springboot.service.EmployeeService;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebController {

    private static final Logger log = LoggerFactory.getLogger(WebController.class);
    @Resource
    private EmployeeService employeeService;
    @Resource
    private AdminService adminService;

    /**
     * 管理员和员工登录
     */
    @PostMapping("/login")
    public Result login(@RequestBody Account account){
        Account result;
        if("ADMIN".equals(account.getRole())){
            result = adminService.login(account);
        } else if("EMP".equals(account.getRole())){
            result = employeeService.login(account);
        } else {
            System.out.println(account);
            return Result.error("500","用户角色错误");
        }
        return Result.success(result);
    }

    @PostMapping("/register")
    public Result register(@RequestBody Employee employee){
        employeeService.register(employee);
        return Result.success();
    }

    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Account account){
        if("ADMIN".equals(account.getRole())){
            adminService.updatePassword(account);
        }else if("EMP".equals(account.getRole())){
            employeeService.updatePassword(account);
        }
        return Result.success();
    }
}
