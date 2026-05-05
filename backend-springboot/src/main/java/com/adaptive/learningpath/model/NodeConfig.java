package com.adaptive.learningpath.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record NodeConfig(
    @Min(0) @Max(600) Integer approximateDurationMinutes, @Valid AssessmentMetadata assessment) {}

