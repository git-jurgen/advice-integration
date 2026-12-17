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

        adviceRequest.getCoverage().stream()
                .filter(coverage -> coverage.getCoverageMode() != null)
                .forEach(coverage -> resolve(coverage.getCoverageMode())
                        .handle(adviceRequest.getContractNumber(), coverage.getCoverageCode()));
    }

    public void handleAll(List<Coverage> coverage, String contractNumber) {
        if (coverage == null) {
            return;
        }

        coverage.stream()
                .filter(item -> item.getCoverageMode() != null)
                .forEach(item -> resolve(item.getCoverageMode())
                        .handle(contractNumber, item.getCoverageCode()));
    }
}
