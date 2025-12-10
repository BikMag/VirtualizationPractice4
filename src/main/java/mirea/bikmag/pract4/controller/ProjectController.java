package mirea.bikmag.pract4.controller;

import lombok.RequiredArgsConstructor;
import mirea.bikmag.pract4.entity.Project;
import mirea.bikmag.pract4.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<Project> create(@RequestParam Long ownerId, @RequestBody Project project) {
        return ResponseEntity.ok(projectService.create(project, ownerId));
    }

    @GetMapping
    public ResponseEntity<List<Project>> list() {
        return ResponseEntity.ok(projectService.list());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> get(@PathVariable Long id) {
        return ResponseEntity.ok(projectService.get(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Project> update(@PathVariable Long id, @RequestBody Project project) {
        return ResponseEntity.ok(projectService.update(id, project));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        projectService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{projectId}/tags/{tagId}")
    public ResponseEntity<Project> addTag(@PathVariable Long projectId, @PathVariable Long tagId) {
        return ResponseEntity.ok(projectService.addTag(projectId, tagId));
    }

    @DeleteMapping("/{projectId}/tags/{tagId}")
    public ResponseEntity<Project> removeTag(@PathVariable Long projectId, @PathVariable Long tagId) {
        return ResponseEntity.ok(projectService.removeTag(projectId, tagId));
    }
}
