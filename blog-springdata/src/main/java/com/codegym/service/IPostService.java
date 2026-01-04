package com.codegym.service;

import com.codegym.model.Post;
import com.codegym.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IPostService {
    List<Post> findAll();

    Page<Post> findAll(Pageable pageable);
    Page<Post> searchByTitle(String title, Pageable pageable);
    Page<Post> findAllByCategory(Category category, Pageable pageable);

    Post findById(Long id);
    void save(Post post);
    void delete(Long id);
}
