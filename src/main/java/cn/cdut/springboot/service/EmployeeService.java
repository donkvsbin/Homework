package cn.cdut.springboot.service;

import cn.cdut.springboot.entity.Account;
import cn.cdut.springboot.entity.Admin;
import cn.cdut.springboot.entity.Employee;
import cn.cdut.springboot.exception.CustomExcpetion;
import cn.cdut.springboot.mapper.EmployeeMapper;
import cn.hutool.core.util.StrUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Resource
    private EmployeeMapper employeeMapper;

    public List<Employee> selectAll(Employee  employee) {
        return employeeMapper.selectAll(employee);
    }

    public Employee selectById(Integer id) {
        return employeeMapper.selectById(id);
    }

    public List<Employee> selectList(Employee employee) {
        return null;
    }

    public PageInfo<Employee> selectByPage(Employee employee, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Employee> list = employeeMapper.selectAll(employee);
        return PageInfo.of(list);
    }

    public int insert(Employee employee) {
        String username = employee.getUsername();
        Employee dbEmployee = employeeMapper.selectByUsername(username);
        if(dbEmployee != null){
            throw new CustomExcpetion("500","账号已存在");
        }
        if(StrUtil.isBlank(employee.getPassword())){
            employee.setPassword("123");
        }
        if(StrUtil.isBlank(employee.getName())){
            employee.setName(employee.getUsername());
        }
        employee.setRole("EMP");
        return employeeMapper.insert(employee);
    }

    public int update(Employee employee) {
        return employeeMapper.update(employee);
    }

    public int delete(Integer id) {
        return employeeMapper.delete(id);
    }

    public int deleteBatch(List<Integer> ids) {
        for (Integer id : ids)
            this.delete(id);
        return ids.size();
    }

    public Employee login(Account account) {
        String username = account.getUsername();
        Employee dbEmployee = employeeMapper.selectByUsername(username);
        if(dbEmployee == null){
            //throw new CustomExcpetion("500","账号不存在");
            throw new RuntimeException("账号不存在");
        }
        String password = account.getPassword();
        if(!dbEmployee.getPassword().equals(password)){
            //throw new CustomExcpetion("500","账号或密码错误");
            throw new RuntimeException("账号或密码错误");
        }
        return dbEmployee;
    }

    public void register(Employee employee) {
        this.insert(employee);
    }

    public void updatePassword(Account account) {
        Integer id = account.getId();
        Employee employee = this.selectById(id);
        if(!employee.getPassword().equals(account.getPassword())){
            throw new RuntimeException("密码错误");
        }else if(account.getNewPassword().equals(account.getConfirmPassword())){
            employee.setPassword(account.getNewPassword());
            this.update(employee);
            return;
        }
    }
}
