package com.example.baitap2.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class DictionaryService {

    private static Map<String, String> data = new HashMap<>();

    static {
        data.put("hello", "xin chào");
        data.put("book", "quyển sách");
        data.put("cat", "con mèo");
        data.put("dog", "con chó");
    }

    public String translate(String word) {
        if (word == null) return null;
        return data.get(word.toLowerCase());
    }
}