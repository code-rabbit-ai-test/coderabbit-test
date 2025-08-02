package com.ohgiraffers.test1.menu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
public class MenuController {

    private List<String> menuList = new ArrayList< >();

    public MenuController() {
        menuList = new ArrayList<>();
        menuList.add("Menu1");
        menuList.add("Menu2");
        menuList.add("Menu3");
        menuList.add("Menu4");
    }

    @GetMapping("/menuList")
    public String menuList() {
        return "menuList 메소드를 호출함.";
    }
}
