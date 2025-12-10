package mirea.bikmag.pract4.service;

import lombok.RequiredArgsConstructor;
import mirea.bikmag.pract4.entity.Tag;
import mirea.bikmag.pract4.exception.ResourceNotFoundException;
import mirea.bikmag.pract4.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagService {
    private final TagRepository tagRepository;

    public Tag create(Tag tag) {
        return tagRepository.save(tag);
    }

    public Tag update(Long id, Tag updated) {
        Tag t = tagRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tag", id));
        t.setName(updated.getName());
        return tagRepository.save(t);
    }

    public Tag get(Long id) {
        return tagRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tag", id));
    }

    public List<Tag> list() {
        return tagRepository.findAll();
    }

    public void delete(Long id) {
        if (!tagRepository.existsById(id)) throw new ResourceNotFoundException("Tag", id);
        tagRepository.deleteById(id);
    }
}
