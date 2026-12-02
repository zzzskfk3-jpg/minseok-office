package com.minseok.minseok_office.controller;

import org.junit.jupiter.api.Test;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/**
 * HomeController가 "/" 주소 요청을 잘 받아서
 * index.html 화면을 정상적으로 그려주는지 확인하는 테스트입니다.
 */
@WebMvcTest(HomeController.class)
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
class HomeControllerTest {

    private final MockMvc mockMvc;

    // 생성자 주입 방식으로 테스트용 가짜 브라우저(MockMvc)를 받아옵니다.
    HomeControllerTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test
    void homePageRendersOfficeDashboard() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(content().string(containsString("민석 비서실")))
                .andExpect(content().string(containsString("대표님, 3명의 비서가 대기 중이에요")))
                .andExpect(content().string(containsString("지휘실")))
                .andExpect(content().string(containsString("피클")))
                .andExpect(content().string(containsString("어사이드")))
                .andExpect(content().string(containsString("대회의실")))
                .andExpect(content().string(containsString("라운지")));
    }
}
