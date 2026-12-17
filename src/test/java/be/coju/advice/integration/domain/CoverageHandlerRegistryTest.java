package be.coju.advice.integration.domain;

import be.coju.advice.integration.web.CoverageMode;
import org.junit.jupiter.api.Test;

import java.util.List;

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
}
