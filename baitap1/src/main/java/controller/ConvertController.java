package controller;

import model.Currency;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import service.ConvertService;

@Controller
public class ConvertController {

    @Autowired
    private ConvertService convertService;

    @GetMapping("/")
    public String showForm() {
        return "index";
    }

    @PostMapping("/convert")
    public String convert(@RequestParam double rate,
                          @RequestParam double usd,
                          Model model) {

        Currency money = convertService.convert(rate, usd);
        model.addAttribute("money", money);

        return "result";
    }
}
