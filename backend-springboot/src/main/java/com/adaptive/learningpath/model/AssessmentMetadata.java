package com.adaptive.learningpath.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record AssessmentMetadata(@Min(1) @Max(10000) int maxScore, @Min(0) @Max(10000) int passingScore) {}

