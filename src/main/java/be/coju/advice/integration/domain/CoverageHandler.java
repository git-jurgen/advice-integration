package be.coju.advice.integration.domain;

import be.coju.advice.integration.web.CoverageMode;

public interface CoverageHandler {
    boolean supports(CoverageMode coverageMode);

    void handle(String contractNumber, String coverageCode);
}
