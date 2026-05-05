package com.adaptive.learningpath.service;

import com.adaptive.learningpath.model.AvailableContentResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

@Service
public class ComponentCatalogService {
  private final ObjectMapper objectMapper;
  private volatile AvailableContentResponse cached;

  public ComponentCatalogService(ObjectMapper objectMapper) {
    this.objectMapper = objectMapper;
  }

  public AvailableContentResponse getAvailableContent() {
    var local = cached;
    if (local != null) {
      return local;
    }
    try (var in = new ClassPathResource("seed/available-content.json").getInputStream()) {
      var parsed = objectMapper.readValue(in, AvailableContentResponse.class);
      cached = parsed;
      return parsed;
    } catch (IOException e) {
      throw new IllegalStateException("Failed to load seed/available-content.json", e);
    }
  }
}

