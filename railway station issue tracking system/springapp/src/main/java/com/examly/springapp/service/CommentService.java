package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Comment;
import com.examly.springapp.repository.CommentRepo;

@Service
public class CommentService {

    private CommentRepo repo;

    public CommentService(CommentRepo repo) {
        this.repo = repo;
    }

    public Comment addComment(Comment comment) {
        return repo.save(comment);
    }

    public List<Comment> getAllComments() {
        return repo.findAll();
    }

    public Comment getCommentById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
