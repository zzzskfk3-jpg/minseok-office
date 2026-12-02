package com.minseok.minseok_office.domain;

import java.util.Objects;

/**
 * 비서 한 명의 정보를 담는 Java 21 record입니다.
 * record는 데이터를 보관하는 용도의 클래스를 간결하게 만들어 주며,
 * 값을 함부로 바꾸지 못하도록 안전하게(불변) 유지합니다.
 */
public record Secretary(
        String id,
        String name,
        String emoji,
        String role,
        SecretaryStatus status,
        String latestReport
) {
    public Secretary {
        Objects.requireNonNull(id, "id는 비어 있을 수 없습니다.");
        Objects.requireNonNull(name, "name은 비어 있을 수 없습니다.");
        Objects.requireNonNull(emoji, "emoji는 비어 있을 수 없습니다.");
        Objects.requireNonNull(role, "role은 비어 있을 수 없습니다.");
        Objects.requireNonNull(status, "status는 비어 있을 수 없습니다.");
        Objects.requireNonNull(latestReport, "latestReport는 비어 있을 수 없습니다.");
    }

    /**
     * 기존 비서 정보는 그대로 두고, 상태(status)만 바꾼 새 Secretary를 돌려줍니다.
     */
    public Secretary withStatus(SecretaryStatus newStatus) {
        return new Secretary(id, name, emoji, role, newStatus, latestReport);
    }
}
