package com.adaptive.learningpath.api;

import com.adaptive.learningpath.model.AvailableContentResponse;
import com.adaptive.learningpath.model.Rule;
import com.adaptive.learningpath.service.ComponentCatalogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
@RequestMapping("/api/components")
public class ComponentsController {
  private final ComponentCatalogService componentCatalogService;

  public ComponentsController(ComponentCatalogService componentCatalogService) {
    this.componentCatalogService = componentCatalogService;
  }

  @GetMapping
  public AvailableContentResponse listComponents() {
    System.out.println("Get api is called.");
    return componentCatalogService.getAvailableContent();
  }
}

