package com.adaptive.learningpath.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Range(
    @NotNull Double min, @NotNull Double max, Boolean minInclusive, Boolean maxInclusive) {}

