package com.adaptive.learningpath.service;

import com.adaptive.learningpath.api.NotFoundException;
import com.adaptive.learningpath.model.LearningPath;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class LearningPathService {
  private final ObjectMapper objectMapper;
  private final Path dataDir;
  private final Map<String, LearningPath> cache = new ConcurrentHashMap<>();

  public LearningPathService(ObjectMapper objectMapper, @Value("${app.dataDir:data}") String dataDir) {
    this.objectMapper = objectMapper;
    this.dataDir = Path.of(dataDir).toAbsolutePath().normalize();
  }

  public List<LearningPath> list() {
    loadFromDiskOnce();
    var list = new ArrayList<>(cache.values());
    list.sort(Comparator.comparing(LearningPath::name, String.CASE_INSENSITIVE_ORDER));
    return list;
  }

  public LearningPath getById(String id) {
    loadFromDiskOnce();
    var existing = cache.get(id);
    if (existing == null) {
      throw new NotFoundException("Learning path not found: " + id);
    }
    return existing;
  }

  public LearningPath save(LearningPath learningPath) {
    String id = learningPath.id();
    if (id == null || id.isBlank()) {
      id = "lp-" + UUID.randomUUID();
    }

    var normalized =
        new LearningPath(
            id,
            learningPath.name(),
            learningPath.description(),
            learningPath.status(),
            learningPath.version(),
            learningPath.canvas(),
            learningPath.nodes(),
            learningPath.edges());

    writeToDisk(normalized);
    cache.put(id, normalized);
    return normalized;
  }

  private void loadFromDiskOnce() {
    if (!cache.isEmpty()) {
      return;
    }
    Path dir = dataDir.resolve("learning-paths");
    if (!Files.exists(dir)) {
      return;
    }
    try (var stream = Files.list(dir)) {
      stream
          .filter(p -> p.getFileName().toString().endsWith(".json"))
          .forEach(
              p -> {
                try {
                  LearningPath lp = objectMapper.readValue(Files.readString(p), LearningPath.class);
                  if (lp.id() != null && !lp.id().isBlank()) {
                    cache.put(lp.id(), lp);
                  }
                } catch (IOException ignored) {
                  // ignore corrupt entries; caller can overwrite by saving again
                }
              });
    } catch (IOException ignored) {
      // best-effort loading
    }
  }

  private void writeToDisk(LearningPath learningPath) {
    Path dir = dataDir.resolve("learning-paths");
    try {
      Files.createDirectories(dir);
      Path file = dir.resolve(learningPath.id() + ".json");
      String json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(learningPath);
      Files.writeString(file, json);
    } catch (IOException e) {
      throw new IllegalStateException("Failed to persist learning path", e);
    }
  }
}

