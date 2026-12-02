/**
 * 민석 비서실 화면 동작(탭 전환, 오피스 맵 캐릭터 클릭 이동)을 담당하는 스크립트입니다.
 */
document.addEventListener("DOMContentLoaded", () => {
    const tabButtons = document.querySelectorAll(".tab-button[data-tab]");
    const tabPanels = document.querySelectorAll(".tab-panel[data-panel]");
    const characterButtons = document.querySelectorAll(".character-button[data-secretary-id]");

    /**
     * 지정한 이름(tabName)의 탭을 활성화하고, 나머지 탭은 숨깁니다.
     */
    function activateTab(tabName, updateUrl = true) {
        tabButtons.forEach((button) => {
            const isSelected = button.dataset.tab === tabName;
            button.classList.toggle("is-active", isSelected);
            button.setAttribute("aria-selected", String(isSelected));
        });

        tabPanels.forEach((panel) => {
            const isSelected = panel.dataset.panel === tabName;
            panel.classList.toggle("is-active", isSelected);
        });

        // 새로고침해도 현재 보고 있던 탭을 유지할 수 있도록 주소창의 ?tab=... 값을 맞춰줍니다.
        if (updateUrl && window.history && window.history.replaceState) {
            const url = new URL(window.location.href);
            if (tabName === "map") {
                url.searchParams.delete("tab");
            } else {
                url.searchParams.set("tab", tabName);
            }
            url.hash = "";
            window.history.replaceState(null, "", url.toString());
        }
    }

    /**
     * 비서현황 탭의 특정 비서 카드로 스크롤하고, 잠깐 테두리 강조 효과를 보여줍니다.
     */
    function focusSecretaryCard(secretaryId) {
        const targetCard = document.getElementById(`secretary-${secretaryId}`);
        if (!targetCard) {
            return;
        }

        targetCard.scrollIntoView({ behavior: "smooth", block: "center" });
        targetCard.classList.remove("is-highlighted");
        // 브라우저가 애니메이션을 다시 시작할 수 있도록 한 프레임 강제 재계산
        void targetCard.offsetWidth;
        targetCard.classList.add("is-highlighted");
    }

    // 1. 상단 5개 탭 버튼 클릭 시 탭 전환
    tabButtons.forEach((button) => {
        button.addEventListener("click", () => {
            activateTab(button.dataset.tab, true);
        });
    });

    // 2. 오피스 맵의 비서 캐릭터를 누르면 비서현황 탭의 그 비서 카드로 이동
    characterButtons.forEach((button) => {
        button.addEventListener("click", () => {
            const secretaryId = button.dataset.secretaryId;
            activateTab("status", true);
            focusSecretaryCard(secretaryId);
        });
    });

    // 3. 상태 변경 후 리다이렉트(#secretary-xxx)로 돌아온 경우 해당 카드 강조
    if (window.location.hash.startsWith("#secretary-")) {
        const secretaryId = window.location.hash.replace("#secretary-", "");
        focusSecretaryCard(secretaryId);
    }
});
