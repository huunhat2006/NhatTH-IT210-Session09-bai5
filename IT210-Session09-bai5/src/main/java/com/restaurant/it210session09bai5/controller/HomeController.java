package com.restaurant.it210session09bai5.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }
}

// p1: sơ đồ luồng
// User click ?lang=ja
//         ↓
// LocaleChangeInterceptor 
//         ↓
// LocaleResolver
//         ↓
// Spring đọc messages_ja.properties
//         ↓
// Thymeleaf render
//         ↓
// UI hiển thị tiếng Nhật

// Chọn: CookieLocaleResolver 
// Vì: Giữ được sau khi tắt trình duyệt, Đúng yêu cầu
