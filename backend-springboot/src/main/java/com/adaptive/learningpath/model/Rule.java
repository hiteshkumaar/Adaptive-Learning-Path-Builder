package com.adaptive.learningpath.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Rule(
    @NotBlank @Size(max = 100) String id,
    @NotNull SourceType sourceType,
    @NotBlank @Size(max = 100) String sourceNodeId,
    @NotNull Metric metric,
    @NotNull ComparisonOperator operator,
    Object value,
    @Valid Range range) {
  public enum SourceType {
    @JsonProperty("assessment")
    ASSESSMENT,
    @JsonProperty("unit")
    UNIT
  }

  public enum Metric {
    @JsonProperty("completion")
    COMPLETION,
    @JsonProperty("passed")
    PASSED,
    @JsonProperty("score")
    SCORE,
    @JsonProperty("score_range")
    SCORE_RANGE,
    @JsonProperty("time_spent_minutes")
    TIME_SPENT_MINUTES,
    @JsonProperty("percentage_completion")
    PERCENTAGE_COMPLETION
  }

  public enum ComparisonOperator {
    @JsonProperty("eq")
    EQ,
    @JsonProperty("ne")
    NE,
    @JsonProperty("gt")
    GT,
    @JsonProperty("gte")
    GTE,
    @JsonProperty("lt")
    LT,
    @JsonProperty("lte")
    LTE,
    @JsonProperty("between")
    BETWEEN
  }
}

