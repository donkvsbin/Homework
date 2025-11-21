package cn.cdut.springboot.service;

import cn.cdut.springboot.entity.Account;
import cn.cdut.springboot.entity.Admin;
import cn.cdut.springboot.exception.CustomExcpetion;
import cn.cdut.springboot.mapper.AdminMapper;
import cn.hutool.core.util.StrUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    @Resource
    private AdminMapper adminMapper;

    public List<Admin> selectAll(Admin  admin) {
        return adminMapper.selectAll(admin);
    }

    public Admin selectById(Integer id) {
        return adminMapper.selectById(id);
    }

    public List<Admin> selectList(Admin admin) {
        return null;
    }

    public PageInfo<Admin> selectByPage(Admin admin, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Admin> list = adminMapper.selectAll(admin);
        return PageInfo.of(list);
    }

    public int insert(Admin admin) {
        String username = admin.getUsername();
        Admin dbAdmin = adminMapper.selectByUsername(username);
        if(dbAdmin != null){
            throw new CustomExcpetion("500","账号已存在");
        }
        if(StrUtil.isBlank(admin.getPassword())){
            admin.setPassword("admin");
        }
        if(StrUtil.isBlank(admin.getName())){
            admin.setName(admin.getUsername());
        }
        admin.setRole("ADMIN");
        return adminMapper.insert(admin);
    }

    public int update(Admin admin) {
        return adminMapper.update(admin);
    }

    public int delete(Integer id) {
        return adminMapper.delete(id);
    }

    public int deleteBatch(List<Integer> ids) {
        for (Integer id : ids)
            this.delete(id);
        return ids.size();
    }

    public Admin login(Account account) {
        String username = account.getUsername();
        Admin dbAdmin = adminMapper.selectByUsername(username);
        if(dbAdmin == null){
            //throw new CustomExcpetion("500","账号不存在");
            throw new RuntimeException("账号不存在");
        }
        String password = account.getPassword();
        if(!dbAdmin.getPassword().equals(password)){
            //throw new CustomExcpetion("500","账号或密码错误");
            throw new RuntimeException("账号或密码错误");
        }
        return dbAdmin;
    }

    public void register(Admin admin) {
        this.insert(admin);
    }

    public void updatePassword(Account account) {
        Integer id = account.getId();
        Admin admin = this.selectById(id);
        if(!admin.getPassword().equals(account.getPassword())){
            throw new RuntimeException("密码错误");
        }else if(account.getNewPassword().equals(account.getConfirmPassword())){
            admin.setPassword(account.getNewPassword());
            this.update(admin);
            return;
        }
    }
}
