package cn.cdut.springboot.mapper;

import cn.cdut.springboot.entity.Employee;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Service;

import java.util.List;

public interface EmployeeMapper {


    List<Employee> selectAll(Employee employee);

    @Select("select * from employee where id=#{id}")
    Employee selectById(Integer id);

    @Insert("INSERT INTO employee (username,password, role, name, sex, no, age, description, departmentId, avatar) " +
            "VALUES (#{username}, #{password}, #{role}, #{name}, #{sex}, #{no}, #{age}, #{description}, #{departmentId}, #{avatar})")
    int insert(Employee employee);

    @Update("UPDATE employee SET username=#{username}, password=#{password}, role=#{role}, name=#{name}, sex=#{sex}, no=#{no}, age=#{age}, description=#{description}, departmentId=#{departmentId}, avatar=#{avatar} WHERE id=#{id}")
    int update(Employee employee);

    @Delete("DELETE FROM employee WHERE id=#{id}")
    int delete(Integer id);

    @Select("select * from employee where username=#{username}")
    Employee selectByUsername(String username);
}
