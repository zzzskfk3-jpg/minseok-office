package com.minseok.minseok_office.domain;

/**
 * 비서의 현재 근무 상태를 나타내는 열거형(enum)입니다.
 * 정해진 3가지 상태(가동 중, 대기 중, 휴식 중)만 사용할 수 있어 오타나 잘못된 값을 막아줍니다.
 */
public enum SecretaryStatus {

    WORKING("가동 중", "working"),
    STANDBY("대기 중", "standby"),
    RESTING("휴식 중", "resting");

    private final String label;
    private final String cssKey;

    SecretaryStatus(String label, String cssKey) {
        this.label = label;
        this.cssKey = cssKey;
    }

    /** 화면에 보여줄 한글 상태 이름 (예: "가동 중") */
    public String getLabel() {
        return label;
    }

    /** CSS 배지 색상을 구분하기 위한 짧은 이름 (예: "working", "standby", "resting") */
    public String getCssKey() {
        return cssKey;
    }
}
