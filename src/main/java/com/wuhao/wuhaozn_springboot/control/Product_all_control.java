package com.wuhao.wuhaozn_springboot.control;

import com.wuhao.wuhaozn_springboot.bean.*;
import com.wuhao.wuhaozn_springboot.server.*;
import com.wuhao.wuhaozn_springboot.util.StateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.LinkedHashSet;
import java.util.Set;

@Controller
@RequestMapping("/content")
public class Product_all_control {
    @Autowired
    product_service productService;

    @Autowired
    patents_service patentsService;

    @Autowired
    case_service caseService;

    @Autowired
    solution_service solutionServices;

    @Autowired
    image_service imageService;
    @PostMapping("/product")
    @ResponseBody
    public StateUtil insert_product(product_bean productBean){
        if(!ObjectUtils.isEmpty(productBean)) {
            String normalizedImages = normalizeImageList(productBean.getProduct_images(), productBean.getProduct_image());
            if (!StringUtils.hasText(normalizedImages)) {
                return new StateUtil("请先上传至少一张产品图片！", 400);
            }
            String firstImage = normalizedImages.split(",")[0];
            productBean.setProduct_image(firstImage);
            productBean.setProduct_images(normalizedImages);
            int code = productService.insert_product(productBean);
            if (code == 1) {
                saveProductImagesToLibrary(productBean.getId(), normalizedImages);
                return new StateUtil("添加成功！",200);
            }

        }else{

            return new StateUtil("添加失败！",400);
        }


        return new StateUtil("添加失败！",400);
    }

    @PostMapping("/patents")
    @ResponseBody
    public StateUtil insert_patents(patents_bean patentsBean){
        if(!ObjectUtils.isEmpty(patentsBean)) {
            int code = patentsService.insert_patents(patentsBean);
            int index=patentsBean.getPatents_image().lastIndexOf("/");
            Image_bean image_bean =new Image_bean();
            image_bean.setImage_name(patentsBean.getPatents_image().substring(index+1));
            image_bean.setImage_type("1");
            image_bean.setImage_to("2");
            image_bean.setImage_to_id(patentsBean.getId());
            imageService.insert_image(image_bean);
            if(code==1){

                return   new StateUtil("添加成功！",200);
            }

        }else{

            return new StateUtil("添加失败！",400);
        }
        return new StateUtil("添加失败！",400);
    }

    @PostMapping("/case")
    @ResponseBody
    public StateUtil insert_case(case_bean caseBean){
        if(!ObjectUtils.isEmpty(caseBean)) {
            int code = caseService.insert_case(caseBean);
            int index=caseBean.getCase_image().lastIndexOf("/");
            Image_bean image_bean =new Image_bean();
            image_bean.setImage_name(caseBean.getCase_image().substring(index+1));
            image_bean.setImage_type("1");
            image_bean.setImage_to("3");
            image_bean.setImage_to_id(caseBean.getId());
            imageService.insert_image(image_bean);
            if(code==1){

                return  new StateUtil("添加成功！",200);
            }

        }else{

            return new StateUtil("添加失败！",400);
        }
        return new StateUtil("添加失败！",400);
    }


    @PostMapping("/solution")
    @ResponseBody
    public StateUtil insert_solution(solution_bean solutionBean){
        if(!ObjectUtils.isEmpty(solutionBean)) {
            int code =solutionServices.insert_solution(solutionBean);
            int index=solutionBean.getSolution_image().lastIndexOf("/");
            Image_bean image_bean =new Image_bean();
            image_bean.setImage_name(solutionBean.getSolution_image().substring(index+1));
            image_bean.setImage_type("1");
            image_bean.setImage_to("4");
            image_bean.setImage_to_id(solutionBean.getId());
            imageService.insert_image(image_bean);
            if(code==1){

                return  new StateUtil("添加成功！",200);
            }

        }else{

            return new StateUtil("添加失败！",400);
        }
        return new StateUtil("添加失败！",400);
    }

    private void saveProductImagesToLibrary(int productId, String imageList) {
        String[] images = imageList.split(",");
        for (int i = 0; i < images.length; i++) {
            String imagePath = images[i] == null ? "" : images[i].trim();
            if (!StringUtils.hasText(imagePath)) {
                continue;
            }
            int index = imagePath.lastIndexOf("/");
            if (index < 0 || index == imagePath.length() - 1) {
                continue;
            }
            Image_bean imageBean = new Image_bean();
            imageBean.setImage_name(imagePath.substring(index + 1));
            // image_type=1 是封面图；2 是产品附加图
            imageBean.setImage_type(i == 0 ? "1" : "2");
            imageBean.setImage_to("1");
            imageBean.setImage_to_id(productId);
            imageService.insert_image(imageBean);
        }
    }

    private String normalizeImageList(String productImages, String coverImage) {
        Set<String> set = new LinkedHashSet<>();
        appendImageSet(set, coverImage);
        appendImageSet(set, productImages);
        return String.join(",", set);
    }

    private void appendImageSet(Set<String> set, String imageSource) {
        if (!StringUtils.hasText(imageSource)) {
            return;
        }
        String[] arr = imageSource.split("[,，]");
        for (String item : arr) {
            String image = item == null ? "" : item.trim();
            if (StringUtils.hasText(image)) {
                set.add(image);
            }
        }
    }
}
