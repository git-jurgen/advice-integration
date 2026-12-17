package be.coju.advice.integration.web;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder
@Jacksonized
public class Coverage {
    private String coverageCode;
    private CoverageMode coverageMode;

    @JsonCreator
    public Coverage(
            @JsonProperty("coverageCode") String coverageCode,
            @JsonProperty("coverageMode") CoverageMode coverageMode) {
        this.coverageCode = coverageCode;
        this.coverageMode = coverageMode;
    }
}
