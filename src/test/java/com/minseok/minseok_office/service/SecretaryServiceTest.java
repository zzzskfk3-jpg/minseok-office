package com.minseok.minseok_office.service;

import com.minseok.minseok_office.domain.Secretary;
import com.minseok.minseok_office.domain.SecretaryStatus;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * SecretaryService가 메모리(List)에 비서 3명을 잘 보관하고,
 * 대기 인원 계산과 상태 변경을 정확히 처리하는지 확인하는 테스트입니다.
 */
class SecretaryServiceTest {

    @Test
    void initializesThreeSecretariesWithDistinctStatuses() {
        SecretaryService service = new SecretaryService();

        List<Secretary> secretaries = service.findAll();

        assertThat(secretaries).hasSize(3);
        assertThat(secretaries)
                .extracting(Secretary::id, Secretary::name, Secretary::status)
                .containsExactly(
                        org.assertj.core.groups.Tuple.tuple("pickle", "피클", SecretaryStatus.WORKING),
                        org.assertj.core.groups.Tuple.tuple("aside", "어사이드", SecretaryStatus.STANDBY),
                        org.assertj.core.groups.Tuple.tuple("secretary", "비서", SecretaryStatus.RESTING)
                );
        assertThat(service.countByStatus(SecretaryStatus.STANDBY)).isEqualTo(1);
    }

    @Test
    void updateStatusChangesSecretaryStatusInMemory() {
        SecretaryService service = new SecretaryService();

        service.updateStatus("pickle", SecretaryStatus.STANDBY);

        Secretary updatedPickle = service.findAll().stream()
                .filter(secretary -> secretary.id().equals("pickle"))
                .findFirst()
                .orElseThrow();

        assertThat(updatedPickle.status()).isEqualTo(SecretaryStatus.STANDBY);
        assertThat(service.countByStatus(SecretaryStatus.STANDBY)).isEqualTo(2);
    }

    @Test
    void updateStatusThrowsWhenIdDoesNotExist() {
        SecretaryService service = new SecretaryService();

        assertThatThrownBy(() -> service.updateStatus("unknown", SecretaryStatus.WORKING))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unknown");
    }
}
