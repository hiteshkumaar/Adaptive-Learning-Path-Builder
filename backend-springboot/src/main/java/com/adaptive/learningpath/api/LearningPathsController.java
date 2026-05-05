package com.adaptive.learningpath.api;

import com.adaptive.learningpath.model.LearningPath;
import com.adaptive.learningpath.service.LearningPathService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/learning-paths")
public class LearningPathsController {
  private final LearningPathService learningPathService;

  public LearningPathsController(LearningPathService learningPathService) {
    this.learningPathService = learningPathService;
  }

  @GetMapping
  public List<LearningPath> listLearningPaths() {
    return learningPathService.list();
  }

  @GetMapping("/{id}")
  public LearningPath getLearningPath(@PathVariable String id) {
    return learningPathService.getById(id);
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public LearningPath saveLearningPath(@Valid @RequestBody LearningPath learningPath) {
    return learningPathService.save(learningPath);
  }
}

