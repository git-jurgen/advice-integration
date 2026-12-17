package be.coju.advice.integration.domain;

import be.coju.advice.integration.web.Coverage;
import be.coju.advice.integration.web.CoverageMode;

import java.util.List;

public interface CoverageHandler {
    boolean supports(CoverageMode coverageMode);

    default void handle(String contractNumber, String coverageCode) {
        handle(contractNumber, List.of(Coverage.builder()
                .coverageCode(coverageCode)
                .build()));
    }

    default void handle(String contractNumber, List<Coverage> coverages) {
        coverages.forEach(coverage -> handle(contractNumber, coverage.getCoverageCode()));
    }
}
