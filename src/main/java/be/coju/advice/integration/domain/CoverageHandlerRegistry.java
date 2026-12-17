package be.coju.advice.integration.domain;

import be.coju.advice.integration.web.AdviceRequest;
import be.coju.advice.integration.web.Coverage;
import be.coju.advice.integration.web.CoverageMode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CoverageHandlerRegistry {
    private final List<CoverageHandler> coverageHandlers;

    public CoverageHandler resolve(CoverageMode coverageMode) {
        return coverageHandlers.stream()
                .filter(handler -> handler.supports(coverageMode))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No handler found for coverage mode: " + coverageMode));
    }

    public void handleAll(AdviceRequest adviceRequest) {
        if (adviceRequest.getCoverage() == null) {
            return;
        }

        handleAll(adviceRequest.getCoverage(), adviceRequest.getContractNumber());
    }

    public void handleAll(List<Coverage> coverage, String contractNumber) {
        if (coverage == null) {
            return;
        }

        coverage.stream()
                .map(Coverage::getCoverageMode)
                .filter(java.util.Objects::nonNull)
                .distinct()
                .forEach(mode -> {
                    List<Coverage> matchingCoverages = coverage.stream()
                            .filter(item -> mode.equals(item.getCoverageMode()))
                            .toList();
                    resolve(mode).handle(contractNumber, matchingCoverages);
                });
    }
}
