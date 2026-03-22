package com.generation.GSbackend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.GSbackend.model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Integer>{

  List<Comment> findAllByOrderByDateDesc();

   List<Comment> findByScore(int score);

   List<Comment> findByProductId(int productId);
   


}
