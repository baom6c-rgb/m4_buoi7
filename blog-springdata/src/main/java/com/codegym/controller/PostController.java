package com.codegym.controller;

import com.codegym.model.Post;
import com.codegym.model.Category;
import com.codegym.service.IPostService;
import com.codegym.service.ICategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/posts")
public class PostController {

    @Autowired
    private IPostService postService;

    @Autowired
    private ICategoryService categoryService;

    // Load categories vào tất cả view
    @ModelAttribute("categories")
    public Iterable<Category> categories() {
        return categoryService.findAll();
    }

    // LIST + PAGING + SEARCH + SORT
    @GetMapping("")
    public String list(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "search", defaultValue = "") String search,
            Model model) {

        Pageable pageable = PageRequest.of(page, 5, Sort.by("createdAt").descending());
        Page<Post> posts;

        if (!search.isEmpty()) {
            posts = postService.searchByTitle(search, pageable);
        } else {
            posts = postService.findAll(pageable);
        }

        model.addAttribute("posts", posts);
        model.addAttribute("search", search);
        return "/post/list";
    }

    // LIST POSTS BY CATEGORY
    @GetMapping("/category/{id}")
    public String listByCategory(
            @PathVariable("id") Long id,
            @RequestParam(name = "page", defaultValue = "0") int page,
            Model model) {

        Pageable pageable = PageRequest.of(page, 5, Sort.by("createdAt").descending());

        Category category = categoryService.findById(id);
        Page<Post> posts = postService.findAllByCategory(category, pageable);

        model.addAttribute("posts", posts);
        model.addAttribute("categoryName", category.getName());
        model.addAttribute("selectedCategoryId", id);

        return "/post/list";
    }

    // CREATE
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("post", new Post());
        return "/post/create";
    }

    @PostMapping("/save")
    public String save(Post post) {
        postService.save(post);
        return "redirect:/posts";
    }

    // VIEW
    @GetMapping("/{id}/view")
    public String view(@PathVariable("id") Long id, Model model) {
        model.addAttribute("post", postService.findById(id));
        return "/post/view";
    }

    // EDIT
    @GetMapping("/{id}/edit")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("post", postService.findById(id));
        return "/post/edit";
    }

    @PostMapping("/update")
    public String update(Post post) {
        postService.save(post);
        return "redirect:/posts";
    }

    // DELETE
    @GetMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id) {
        postService.delete(id);
        return "redirect:/posts";
    }
}
