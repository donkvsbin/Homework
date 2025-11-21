package cn.cdut.springboot.controller;

import cn.cdut.springboot.common.Result;
import cn.cdut.springboot.entity.Admin;
import cn.cdut.springboot.entity.Employee;
import cn.cdut.springboot.service.AdminService;
import cn.cdut.springboot.service.EmployeeService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/admin")
public class AdminController {

    @Resource
    private AdminService adminService;

    /**
     * 查询所有员工
     */
    @GetMapping("/selectAll")
    public Result selectAll(Admin admin){
        List<Admin> list = adminService.selectAll(admin);
        return Result.success(list);
    }

    /**
     * 根据id查询员工
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id){
        Admin admin = adminService.selectById(id);
        return Result.success(admin);
    }

    @GetMapping("/selectOne")
    public Result selectOne(@RequestParam Integer id,@RequestParam(required = false) String no){
        return Result.success(adminService.selectById(id));
    }


    @GetMapping("/selectList")
    public Result selectList(Admin admin){
        List<Admin> list = adminService.selectList(admin);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectByPage")
    public Result selectByPage(Admin admin,
                               @RequestParam(defaultValue = "1") Integer pageNum,
                               @RequestParam(defaultValue = "5") Integer pageSize){
        PageInfo<Admin> list = adminService.selectByPage(admin,pageNum,pageSize);
        return Result.success(list);
    }


    /**
     * 添加员工
     */
    @PostMapping("/insert")
    public Result insert(@Valid @RequestBody Admin admin, BindingResult br){
        if (br.hasErrors()){
            return Result.error();
        }
        // 简单空值保护，按实际字段调整
        if (admin == null || (admin.getName() == null || admin.getName().trim().isEmpty())){
            return Result.error();
        }
        // 打印/记录入参，便于排查大量空数据来源
        System.out.println("插入请求 Admin: " + admin);
        int result = adminService.insert(admin);
        if (result == 1){
            return Result.success("添加成功");
        }
        return Result.error();
    }

    /**
     * 修改员工
     */
    @PutMapping("/update")
    public Result update(@RequestBody Admin admin){
        int result = adminService.update(admin);
        if (result == 1){
            return Result.success("修改成功");
        }
        return Result.error();
    }

    /**
     * 删除员工
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        int result = adminService.delete(id);
        if (result == 1){
            return Result.success("删除成功");
        }
        return Result.error();
    }

    /**
     * 批量删除员工
     */
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> ids){
        if (ids == null || ids.isEmpty()){
            return Result.error();
        }
        else {
            adminService.deleteBatch(ids);
            return Result.success("批量删除成功");
        }

    }


}
