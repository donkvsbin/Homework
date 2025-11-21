package cn.cdut.springboot.controller;

import cn.cdut.springboot.common.Result;
import cn.cdut.springboot.exception.CustomExcpetion;
import cn.hutool.core.io.FileUtil;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/files")
public class FileController {

    //获取当前项目的根路径 C:\Users\Mello\Desktop\Homework\JavaWeb\springboot
    private static final String filePath = System.getProperty("user.dir") +  "/files/";

    /**
     * 文件上传
     * @param file
     * @return
     */
    @PostMapping("/upload")
    public Result upload(MultipartFile file) {
        String originalFilename = file.getOriginalFilename(); // xxx.png
        if(!FileUtil.isDirectory(filePath)){ //若目录不存在
            FileUtil.mkdir(filePath); //创建目录
        }

        String fileName = System.currentTimeMillis() + "_" + originalFilename; // 时间戳 + xxx.png避免重名
        String realPath = filePath + fileName;
        try {
            FileUtil.writeBytes(file.getBytes(), realPath);
        } catch (IOException e) {
            e.printStackTrace();
            throw new CustomExcpetion("500","文件上传失败");
        }

        //http://localhost:8081/files/download/12345678_xxx.png
        String url = "http://localhost:8081/files/download/" + fileName;
        return Result.success(url);
    }

    /**
     * 文件下载
     */
    @GetMapping("/download/{fileName}")
    public void download(@PathVariable String fileName, HttpServletResponse  response) {
        try {
            response.addHeader("Content-Disposition", "attachment;fileName=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));
            response.setContentType("application/octet-stream");
            String realPath = filePath + fileName;
            OutputStream os =  response.getOutputStream();
            // 获取文件字节流
            byte[] bytes = FileUtil.readBytes(realPath);
            os.write(bytes);
            os.flush();
            os.close();
        } catch (IOException e) {
            throw new CustomExcpetion("500","文件下载失败");
        }
    }
}
