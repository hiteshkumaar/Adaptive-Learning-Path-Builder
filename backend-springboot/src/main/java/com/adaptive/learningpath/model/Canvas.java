package com.adaptive.learningpath.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Canvas(@Min(0) @Max(4) Double zoom, Double offsetX, Double offsetY) {}

