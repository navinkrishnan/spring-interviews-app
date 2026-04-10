package com.example.reviews;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewRepository repository;

    public ReviewController(ReviewRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Review create(@RequestBody Review review) {
        return repository.save(review);
    }

    @GetMapping("/{id}")
    public Review get(@PathVariable Long id) {
        return repository.findById(id).get();
    }
}
