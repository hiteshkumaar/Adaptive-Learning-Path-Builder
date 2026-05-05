package com.adaptive.learningpath.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record Node(
    @NotBlank @Size(max = 100) String id,
    @NotBlank @Size(max = 100) String componentId,
    @NotNull NodeType type,
    @NotBlank @Size(max = 150) String label,
    @JsonInclude(JsonInclude.Include.NON_NULL) @Size(max = 1000) String description,
    @NotNull @Valid Position position,
    @JsonInclude(JsonInclude.Include.NON_NULL) @Valid NodeConfig config) {
  public enum NodeType {
    @JsonProperty("start")
    START,
    @JsonProperty("unit")
    UNIT,
    @JsonProperty("assessment")
    ASSESSMENT,
    @JsonProperty("end")
    END
  }
}

