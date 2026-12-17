package be.coju.advice.integration.domain;

import be.coju.advice.integration.web.Coverage;
import be.coju.advice.integration.web.CoverageMode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class DeleteCoverageHandler implements CoverageHandler {
    @Override
    public boolean supports(CoverageMode coverageMode) {
        return CoverageMode.DELETE.equals(coverageMode);
    }

    @Override
    public void handle(String contractNumber, List<Coverage> coverages) {
        log.info("Deleting coverages {} from contract {}", coverageCodes(coverages), contractNumber);
    }

    private List<String> coverageCodes(List<Coverage> coverages) {
        return coverages.stream()
                .map(Coverage::getCoverageCode)
                .toList();
    }
}
