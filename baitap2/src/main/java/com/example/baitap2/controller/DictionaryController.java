package com.example.baitap2.controller;

import com.example.baitap2.service.DictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DictionaryController {

    @Autowired
    private DictionaryService dictionaryService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/translate")
    public String translate(@RequestParam String keyword, Model model) {
        String result = dictionaryService.translate(keyword);
        if (result == null) {
            model.addAttribute("message", "Không tìm thấy từ!");
        } else {
            model.addAttribute("keyword", keyword);
            model.addAttribute("result", result);
        }
        return "result";
    }
}