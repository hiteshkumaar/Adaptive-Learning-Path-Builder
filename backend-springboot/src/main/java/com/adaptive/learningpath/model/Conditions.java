package com.adaptive.learningpath.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record Conditions(@NotNull Operator operator, @NotNull @Valid List<Rule> rules) {
  public enum Operator {
    @JsonProperty("AND")
    AND,
    @JsonProperty("OR")
    OR
  }
}

