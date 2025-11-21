package cn.cdut.springboot.mapper;

import cn.cdut.springboot.entity.Admin;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Service;

import java.util.List;

public interface AdminMapper {


    List<Admin> selectAll(Admin admin);

    @Select("select * from admin where id=#{id}")
    Admin selectById(Integer id);

    @Insert("INSERT INTO admin (username,password, name, role, avatar) " +
            "VALUES (#{username}, #{password}, #{name} , #{role} , #{avatar})")
    int insert(Admin admin);

    @Update("UPDATE admin SET username=#{username}, password=#{password}, role=#{role}, name=#{name}, avatar=#{avatar} WHERE id=#{id}")
    int update(Admin admin);

    @Delete("DELETE FROM admin WHERE id=#{id}")
    int delete(Integer id);

    @Select("select * from admin where username=#{username}")
    Admin selectByUsername(String username);
}
