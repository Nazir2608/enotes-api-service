package com.nazir.enotes.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nazir.enotes.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Integer> {

	List<Todo> findByCreatedBy(Integer userId);

}
