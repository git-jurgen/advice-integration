package be.coju.advice.integration.domain;

import be.coju.advice.integration.web.CoverageMode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class DeleteCoverageHandler implements CoverageHandler {
    @Override
    public boolean supports(CoverageMode coverageMode) {
        return CoverageMode.DELETE.equals(coverageMode);
    }

    @Override
    public void handle(String contractNumber, String coverageCode) {
        log.info("Deleting coverage {} from contract {}", coverageCode, contractNumber);
    }
}
