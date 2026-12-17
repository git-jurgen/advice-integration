package be.coju.advice.integration.domain;

import be.coju.advice.integration.web.Coverage;
import be.coju.advice.integration.web.CoverageMode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class AddCoverageHandler implements CoverageHandler {
    @Override
    public boolean supports(CoverageMode coverageMode) {
        return CoverageMode.ADD.equals(coverageMode);
    }

    @Override
    public void handle(String contractNumber, List<Coverage> coverages) {
        log.info("Adding coverages {} to contract {}", coverageCodes(coverages), contractNumber);
    }

    private List<String> coverageCodes(List<Coverage> coverages) {
        return coverages.stream()
                .map(Coverage::getCoverageCode)
                .toList();
    }
}
