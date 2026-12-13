package com.mastermartini.backend.content;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentRepository extends JpaRepository<Content, String> {

    List<Content> findAllByOrderByTitleAsc();
}
