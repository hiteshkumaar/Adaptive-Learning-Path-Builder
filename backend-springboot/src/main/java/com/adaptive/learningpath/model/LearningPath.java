package com.adaptive.learningpath.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record LearningPath(
    @JsonInclude(JsonInclude.Include.NON_NULL) @Size(max = 100) String id,
    @NotBlank @Size(max = 150) String name,
    @JsonInclude(JsonInclude.Include.NON_NULL) @Size(max = 1000) String description,
    @NotNull Status status,
    @JsonInclude(JsonInclude.Include.NON_NULL) @Min(1) Integer version,
    @JsonInclude(JsonInclude.Include.NON_NULL) @Valid Canvas canvas,
    @NotNull @Valid List<Node> nodes,
    @NotNull @Valid List<Edge> edges) {
  public enum Status {
    @JsonProperty("draft")
    DRAFT,
    @JsonProperty("published")
    PUBLISHED
  }
}

