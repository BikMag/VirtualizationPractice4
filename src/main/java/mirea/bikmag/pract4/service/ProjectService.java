package mirea.bikmag.pract4.service;

import lombok.RequiredArgsConstructor;
import mirea.bikmag.pract4.entity.Project;
import mirea.bikmag.pract4.entity.Tag;
import mirea.bikmag.pract4.entity.User;
import mirea.bikmag.pract4.exception.ResourceNotFoundException;
import mirea.bikmag.pract4.repository.ProjectRepository;
import mirea.bikmag.pract4.repository.TagRepository;
import mirea.bikmag.pract4.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final TagRepository tagRepository;

    public Project create(Project project, Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("User", ownerId));
        project.setOwner(owner);
        return projectRepository.save(project);
    }

    public Project update(Long id, Project updated) {
        Project p = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", id));

        p.setName(updated.getName());
        p.setDescription(updated.getDescription());
        return projectRepository.save(p);
    }

    public Project get(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", id));
    }

    public List<Project> list() {
        return projectRepository.findAll();
    }

    public void delete(Long id) {
        if (!projectRepository.existsById(id)) throw new ResourceNotFoundException("Project", id);
        projectRepository.deleteById(id);
    }

    public Project addTag(Long projectId, Long tagId) {
        Project p = get(projectId);
        Tag t = tagRepository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Tag", tagId));
        p.getTags().add(t);
        return projectRepository.save(p);
    }

    public Project removeTag(Long projectId, Long tagId) {
        Project p = get(projectId);
        Tag t = tagRepository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Tag", tagId));
        p.getTags().remove(t);
        return projectRepository.save(p);
    }
}
