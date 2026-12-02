package com.minseok.minseok_office.controller;

import com.minseok.minseok_office.service.SecretaryService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/**
 * HomeController가 SecretaryService에서 비서 목록을 받아 화면을 잘 그리고,
 * 비서 상태 변경(POST) 요청을 저장한 뒤 비서현황 탭으로 돌아오는지 확인하는 테스트입니다.
 */
@WebMvcTest(HomeController.class)
@Import(SecretaryService.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
class HomeControllerTest {

    private final MockMvc mockMvc;

    // 생성자 주입 방식으로 테스트용 가짜 브라우저(MockMvc)를 받아옵니다.
    HomeControllerTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test
    void homePageRendersOfficeDashboardFromServiceData() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(content().string(containsString("민석 비서실")))
                .andExpect(content().string(containsString("대표님, 1명의 비서가 대기 중이에요")))
                .andExpect(content().string(containsString("총 4명 출근")))
                .andExpect(content().string(containsString("피클")))
                .andExpect(content().string(containsString("어사이드")))
                .andExpect(content().string(containsString("비서")))
                .andExpect(content().string(containsString("폰 담당 · 일정·연락처")))
                .andExpect(content().string(containsString("status-working")))
                .andExpect(content().string(containsString("status-standby")))
                .andExpect(content().string(containsString("status-resting")))
                .andExpect(content().string(containsString("data-secretary-id=\"pickle\"")))
                .andExpect(content().string(containsString("/js/app.js")));
    }

    @Test
    void updateStatusSavesInMemoryAndRedirectsToStatusTab() throws Exception {
        mockMvc.perform(post("/secretaries/pickle/status")
                        .param("status", "STANDBY"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/?tab=status#secretary-pickle"));

        mockMvc.perform(get("/").param("tab", "status"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("대표님, 2명의 비서가 대기 중이에요")))
                .andExpect(content().string(containsString("class=\"tab-panel panel-status is-active\"")));
    }
}
