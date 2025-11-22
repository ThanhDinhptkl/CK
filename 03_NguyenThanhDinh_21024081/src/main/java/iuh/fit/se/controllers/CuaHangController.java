package iuh.fit.se.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import iuh.fit.se.repositories.CuaHangRepository;

@Controller
@RequestMapping("/cuahang")
public class CuaHangController {

    @Autowired
    private CuaHangRepository cuaHangRepository;

    @GetMapping
    public String getAllCuaHangs(Model model) {
        model.addAttribute("listCuaHangs", cuaHangRepository.findAll());
        return "cuahang"; // Tên file giao diện Thymeleaf
    }
}
