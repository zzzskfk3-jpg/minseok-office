package com.minseok.minseok_office.service;

import com.minseok.minseok_office.domain.Secretary;
import com.minseok.minseok_office.domain.SecretaryStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 비서 목록을 메모리(List)에서 관리하고,
 * 비서 조회·대기 인원 계산·상태 변경 같은 업무 로직을 담당하는 서비스입니다.
 */
@Service
public class SecretaryService {

    // 아직 데이터베이스를 쓰지 않으므로, 서버가 켜져 있는 동안 메모리의 List에 비서 3명을 보관합니다.
    private final List<Secretary> secretaries;

    public SecretaryService() {
        this.secretaries = new ArrayList<>(List.of(
                new Secretary(
                        "pickle",
                        "피클",
                        "🐰",
                        "폰 담당 · 일정·연락처",
                        SecretaryStatus.WORKING,
                        "오늘 오후 일정 알림과 연락처 정리를 진행하고 있어요."
                ),
                new Secretary(
                        "aside",
                        "어사이드",
                        "🐻",
                        "PC 담당 · 웹조사·문서·코딩",
                        SecretaryStatus.STANDBY,
                        "요청하신 자료 조사와 문서 초안 정리를 마치고 대기 중이에요."
                ),
                new Secretary(
                        "secretary",
                        "비서",
                        "🐱",
                        "총괄 · 노션 정리",
                        SecretaryStatus.RESTING,
                        "비서실 노션 대시보드와 주간 체크리스트를 최신화하고 쉬고 있어요."
                )
        ));
    }

    /**
     * 전체 비서 목록을 돌려줍니다.
     * 외부에서 리스트를 임의로 수정하지 못하도록 읽기 전용 복사본을 반환합니다.
     */
    public synchronized List<Secretary> findAll() {
        return List.copyOf(secretaries);
    }

    /**
     * 특정 상태(예: 대기 중)에 있는 비서가 몇 명인지 계산합니다.
     */
    public synchronized long countByStatus(SecretaryStatus status) {
        Objects.requireNonNull(status, "status는 비어 있을 수 없습니다.");
        return secretaries.stream()
                .filter(secretary -> secretary.status() == status)
                .count();
    }

    /**
     * id로 비서를 찾아 상태를 바꾸고 메모리에 저장합니다.
     */
    public synchronized void updateStatus(String id, SecretaryStatus newStatus) {
        Objects.requireNonNull(id, "id는 비어 있을 수 없습니다.");
        Objects.requireNonNull(newStatus, "newStatus는 비어 있을 수 없습니다.");

        for (int i = 0; i < secretaries.size(); i++) {
            Secretary current = secretaries.get(i);
            if (current.id().equals(id)) {
                secretaries.set(i, current.withStatus(newStatus));
                return;
            }
        }
        throw new IllegalArgumentException("존재하지 않는 비서 id입니다: " + id);
    }
}
