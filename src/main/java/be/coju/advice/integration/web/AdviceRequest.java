package be.coju.advice.integration.web;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Value
@Builder
@Jacksonized
public class AdviceRequest {
    private String contractNumber;
    private boolean hasScheduledPayment;

    @JsonAlias({"operations", "operationTypes", "operationType"})
    private List<Operation> operations;

    @JsonAlias({"coverage", "coverages"})
    private List<Coverage> coverage;

    @JsonCreator
    public AdviceRequest(
            @JsonProperty("contractNumber") String contractNumber,
            @JsonProperty("hasScheduledPayment") boolean hasScheduledPayment,
            @JsonProperty("operations") List<Operation> operations,
            @JsonProperty("coverage") List<Coverage> coverage) {
        this.contractNumber = contractNumber;
        this.hasScheduledPayment = hasScheduledPayment;
        this.operations = operations;
        this.coverage = coverage;
    }

    public AdviceRequest(
            String contractNumber,
            boolean hasScheduledPayment,
            List<Operation> operations) {
        this(contractNumber, hasScheduledPayment, operations, null);
    }

    public boolean hasScheduledPayment() {
        return hasScheduledPayment;
    }

    public List<OperationType> getOperationTypes() {
        return operations.stream()
                .map(Operation::getOperationType)
                .toList();
    }

    public List<Coverage> getCoverages() {
        return coverage;
    }

    public AdviceRequest forOperationType(OperationType operationType) {
        return AdviceRequest.builder()
                .contractNumber(contractNumber)
                .hasScheduledPayment(hasScheduledPayment)
                .operations(getOperationsOfOperationType(operationType))
                .coverage(coverage)
                .build();
    }

    private List<Operation> getOperationsOfOperationType(OperationType operationType) {
        return operations.stream()
                .filter(op -> op.getOperationType().equals(operationType))
                .toList();
    }
}
