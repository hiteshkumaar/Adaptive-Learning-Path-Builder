package com.adaptive.learningpath.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record AvailableContentResponse(@NotNull @Valid List<Component> items, @Min(0) int totalCount) {}

