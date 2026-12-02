package com.minseok.minseok_office.controller;

import com.minseok.minseok_office.domain.Secretary;
import com.minseok.minseok_office.domain.SecretaryStatus;
import com.minseok.minseok_office.service.SecretaryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Set;

/**
 * 웹 브라우저의 요청을 받아 서비스(SecretaryService)에 일을 시키고,
 * 그 결과를 index.html 화면으로 넘겨주는 컨트롤러입니다.
 */
@Controller
public class HomeController {

    private static final Set<String> ALLOWED_TABS = Set.of("map", "meeting", "work", "status", "memo");

    private final SecretaryService secretaryService;

    // 생성자 주입: 스프링이 자동으로 SecretaryService를 만들어 이 자리에 넣어줍니다.
    public HomeController(SecretaryService secretaryService) {
        this.secretaryService = secretaryService;
    }

    /**
     * 기본 주소("/")로 접속했을 때 실행됩니다.
     * 비서 목록과 대기 인원 수를 Model에 담아 Thymeleaf(index.html)로 전달합니다.
     */
    @GetMapping("/")
    public String home(
            @RequestParam(defaultValue = "map") String tab,
            Model model
    ) {
        List<Secretary> secretaries = secretaryService.findAll();
        long standbyCount = secretaryService.countByStatus(SecretaryStatus.STANDBY);
        String activeTab = ALLOWED_TABS.contains(tab) ? tab : "map";

        model.addAttribute("secretaries", secretaries);
        model.addAttribute("standbyCount", standbyCount);
        model.addAttribute("totalMemberCount", secretaries.size() + 1); // 대표 민석 1명 + 비서들
        model.addAttribute("statuses", SecretaryStatus.values());
        model.addAttribute("activeTab", activeTab);

        return "index";
    }

    /**
     * 비서현황 카드에서 상태 변경 버튼을 눌렀을 때(POST 요청) 실행됩니다.
     * 서버 메모리에 상태를 저장한 뒤, 비서현황 탭의 같은 화면으로 다시 돌아옵니다.
     */
    @PostMapping("/secretaries/{id}/status")
    public String updateStatus(
            @PathVariable String id,
            @RequestParam SecretaryStatus status
    ) {
        secretaryService.updateStatus(id, status);

        String redirectUrl = UriComponentsBuilder.fromPath("/")
                .queryParam("tab", "status")
                .fragment("secretary-" + id)
                .encode()
                .toUriString();

        return "redirect:" + redirectUrl;
    }
}
