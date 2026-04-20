package com.example.demo8.controller;



import com.example.demo8.common.Dish;
import com.example.demo8.service.AdminDishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminDishController {

    @Autowired
    private AdminDishService service;

    // 👉 vào trang edit
    @GetMapping("/bai3/edit/{id}")
    public String showEdit(@PathVariable("id") int id, Model model) {

        Dish dish = service.findById(id);

        // ❗ bẫy dữ liệu
        if (dish == null) {
            model.addAttribute("error", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai2/dishes";
        }

        model.addAttribute("dish", dish);
        return "edit-dish";
    }
}