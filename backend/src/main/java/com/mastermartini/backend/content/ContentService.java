package com.mastermartini.backend.content;

import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ContentService {

    private final ContentRepository repository;

    public ContentService(ContentRepository repository) {
        this.repository = repository;
    }

    public List<Content> findAll() {
        return repository.findAllByOrderByTitleAsc();
    }

    public Content findById(String id) {
        return repository.findById(id).orElseThrow(() -> new ContentNotFoundException(id));
    }

    public Content create(Content content) {
        if (content.getId() == null || content.getId().isBlank()) {
            content.setId(content.getType().toLowerCase() + "-" + UUID.randomUUID());
        }
        return repository.save(content);
    }

    public Content update(String id, Content content) {
        if (!repository.existsById(id)) {
            throw new ContentNotFoundException(id);
        }
        content.setId(id);
        return repository.save(content);
    }

    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new ContentNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
