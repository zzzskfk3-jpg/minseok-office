package com.minseok.minseok_office.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 웹 브라우저에서 처음 들어오는 주소("/")를 처리하는 컨트롤러입니다.
 * 요청이 들어오면 templates 폴더 안의 index.html 화면을 보여줍니다.
 */
@Controller
public class HomeController {

    /**
     * 기본 주소("/")로 접속했을 때 실행됩니다.
     * "index"라는 글자를 돌려주면, Thymeleaf가 자동으로
     * src/main/resources/templates/index.html 파일을 찾아 화면으로 그려줍니다.
     */
    @GetMapping("/")
    public String home() {
        return "index";
    }
}
