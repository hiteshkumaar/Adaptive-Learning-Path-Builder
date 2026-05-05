package com.adaptive.learningpath.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record Component(
    @NotBlank @Size(max = 100) String id,
    @NotBlank @Size(max = 150) String title,
    @NotBlank @Size(max = 280) String shortDescription,
    @NotNull ComponentType type,
    @Min(1) @Max(600) int approximateDurationMinutes,
    @Valid @JsonInclude(JsonInclude.Include.NON_NULL) ComponentMetadata metadata) {
  public enum ComponentType {
    @JsonProperty("unit")
    UNIT,
    @JsonProperty("assessment")
    ASSESSMENT
  }
}

