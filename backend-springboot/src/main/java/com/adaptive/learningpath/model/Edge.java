package com.adaptive.learningpath.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record Edge(
    @NotBlank @Size(max = 100) String id,
    @NotBlank @Size(max = 100) String sourceNodeId,
    @NotBlank @Size(max = 100) String targetNodeId,
    @JsonInclude(JsonInclude.Include.NON_NULL) @Size(max = 150) String label,
    @JsonInclude(JsonInclude.Include.NON_NULL) @Min(1) Integer priority,
    @JsonInclude(JsonInclude.Include.NON_NULL) Boolean isDefault,
    @NotNull @Valid Conditions conditions) {}

