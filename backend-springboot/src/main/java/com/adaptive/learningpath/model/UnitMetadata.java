package com.adaptive.learningpath.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record UnitMetadata(@Min(1) @Max(600) int recommendedMinutes) {}

