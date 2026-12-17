package be.coju.advice.integration.domain;

import be.coju.advice.integration.web.AdviceRequest;
import be.coju.advice.integration.web.Coverage;
import be.coju.advice.integration.web.CoverageMode;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class CoverageHandlerRegistryTest {
    private final AddCoverageHandler addCoverageHandler = new AddCoverageHandler();
    private final DeleteCoverageHandler deleteCoverageHandler = new DeleteCoverageHandler();
    private final CoverageHandlerRegistry registry =
            new CoverageHandlerRegistry(List.of(addCoverageHandler, deleteCoverageHandler));

    @Test
    void resolvesAddCoverageHandler() {
        assertInstanceOf(AddCoverageHandler.class, registry.resolve(CoverageMode.ADD));
    }

    @Test
    void resolvesDeleteCoverageHandler() {
        assertInstanceOf(DeleteCoverageHandler.class, registry.resolve(CoverageMode.DELETE));
    }

    @Test
    void handlesAllCoveragesForEachModeTogether() {
        RecordingCoverageHandler addHandler = new RecordingCoverageHandler(CoverageMode.ADD);
        RecordingCoverageHandler deleteHandler = new RecordingCoverageHandler(CoverageMode.DELETE);
        CoverageHandlerRegistry recordingRegistry =
                new CoverageHandlerRegistry(List.of(addHandler, deleteHandler));

        AdviceRequest adviceRequest = AdviceRequest.builder()
                .contractNumber("CONTRACT-1")
                .coverage(List.of(
                        Coverage.builder().coverageCode("A1").coverageMode(CoverageMode.ADD).build(),
                        Coverage.builder().coverageCode("D1").coverageMode(CoverageMode.DELETE).build(),
                        Coverage.builder().coverageCode("A2").coverageMode(CoverageMode.ADD).build()))
                .build();

        recordingRegistry.handleAll(adviceRequest);

        assertEquals(1, addHandler.invocations.size());
        assertEquals(List.of("A1", "A2"), addHandler.invocations.getFirst());
        assertEquals(1, deleteHandler.invocations.size());
        assertEquals(List.of("D1"), deleteHandler.invocations.getFirst());
    }

    private static class RecordingCoverageHandler implements CoverageHandler {
        private final CoverageMode mode;
        private final List<List<String>> invocations = new ArrayList<>();

        private RecordingCoverageHandler(CoverageMode mode) {
            this.mode = mode;
        }

        @Override
        public boolean supports(CoverageMode coverageMode) {
            return mode.equals(coverageMode);
        }

        @Override
        public void handle(String contractNumber, List<Coverage> coverages) {
            invocations.add(coverages.stream()
                    .map(Coverage::getCoverageCode)
                    .toList());
        }
    }
}
