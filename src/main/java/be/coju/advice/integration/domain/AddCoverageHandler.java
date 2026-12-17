package be.coju.advice.integration.domain;

import be.coju.advice.integration.web.CoverageMode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AddCoverageHandler implements CoverageHandler {
    @Override
    public boolean supports(CoverageMode coverageMode) {
        return CoverageMode.ADD.equals(coverageMode);
    }

    @Override
    public void handle(String contractNumber, String coverageCode) {
        log.info("Adding coverage {} to contract {}", coverageCode, contractNumber);
    }
}
