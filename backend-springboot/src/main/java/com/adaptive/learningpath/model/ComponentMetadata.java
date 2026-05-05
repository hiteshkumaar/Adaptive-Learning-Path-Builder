package com.adaptive.learningpath.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ComponentMetadata(@Valid AssessmentMetadata assessment, @Valid UnitMetadata unit) {}

