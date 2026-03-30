package com.wuhao.wuhaozn_springboot.control;

import com.wuhao.wuhaozn_springboot.util.Uploadimage_load;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ClassUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Controller
public class upload_image {



    @PostMapping("/upload_image")
    @ResponseBody
    public Uploadimage_load handleUploadImage(@RequestParam(value = "file") MultipartFile file, Model model) throws IOException {
        if(!file.isEmpty()) {

            String file_name = file.getOriginalFilename();
            String fuffixname = file_name.substring(file_name.lastIndexOf("."));


            String path = ClassUtils.getDefaultClassLoader().getResource("").getPath() + "static/layuimini/image_out/";
            path = URLDecoder.decode(path, StandardCharsets.UTF_8.name());
            File folder = new File(path);
            if (!folder.exists() && !folder.mkdirs()) {
                return new Uploadimage_load("图片上传失败，目录创建失败","",400);
            }

            String filePath =  UUID.randomUUID() + fuffixname;


            File file1 = new File(folder, filePath);

            file.transferTo(file1);



            System.out.println("上传完成！！");
            return new Uploadimage_load("图片上传成功",filePath,200);

        }else {

            System.out.println("文件为空！！");

        }
        return new Uploadimage_load("图片上传失败","",400);
    }

    @GetMapping("/upload")
    public String upload(){


        return "page/upload";
    }

}
