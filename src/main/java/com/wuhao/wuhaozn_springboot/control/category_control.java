package com.wuhao.wuhaozn_springboot.control;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.wuhao.wuhaozn_springboot.bean.category_bean;
import com.wuhao.wuhaozn_springboot.server.category_service;
import com.wuhao.wuhaozn_springboot.util.StateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/category")
public class category_control {

    @Autowired
    category_service categoryService;

    @GetMapping("/category_table")
    public String category_table() {
        return "page/table_category";
    }

    @GetMapping("/category_show_table")
    @ResponseBody
    public Map<String, Object> category_show_table(@RequestParam("page") int num, @RequestParam("limit") int size) {
        IPage<category_bean> iPage = categoryService.select_category_page(num, size);
        long total = iPage.getTotal();
        List<category_bean> list = iPage.getRecords();

        Map<String, Object> map = new HashMap<>();
        map.put("code", 0);
        map.put("msg", "");
        map.put("count", total);
        map.put("data", list);
        return map;
    }

    @GetMapping("/all")
    @ResponseBody
    public List<category_bean> all_category() {
        return categoryService.select_category_by_name(null);
    }

    @PostMapping("/add_category")
    @ResponseBody
    public StateUtil add_category(category_bean categoryBean) {
        if (!ObjectUtils.isEmpty(categoryBean)) {
            int code = categoryService.insert_category(categoryBean);
            if (code == 1) {
                return new StateUtil("添加成功！", 200);
            }
        }
        return new StateUtil("添加失败！", 400);
    }

    @PostMapping("/update_category")
    @ResponseBody
    public StateUtil update_category(category_bean categoryBean) {
        if (!ObjectUtils.isEmpty(categoryBean) && categoryBean.getId() > 0) {
            int code = categoryService.update_category(categoryBean);
            if (code == 1) {
                return new StateUtil("更新成功！", 200);
            }
        }
        return new StateUtil("更新失败！", 400);
    }

    @PostMapping("/delete_id")
    @ResponseBody
    public StateUtil delete_id(@RequestParam("id") int id) {
        int tf = categoryService.delete_category(id);
        if (tf == 1) {
            return new StateUtil("成功", 200);
        }
        return new StateUtil("失败", 400);
    }
}
