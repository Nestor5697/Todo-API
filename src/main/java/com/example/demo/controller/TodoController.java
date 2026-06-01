package com.example.demo.controller;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Todo;
import com.example.demo.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.TodoDTO;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

  private final TodoService todoService;

  @Autowired
  public TodoController(TodoService todoService) {
    this.todoService = todoService;
  }

  @GetMapping
  public List<TodoDTO> getAllTodos(){
    return todoService.getAllTodos();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Todo> getTodoById(@PathVariable Long id) {
    Todo todo = todoService.getTodoById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con el id: " + id));
    return ResponseEntity.ok(todo);
  }

  @PostMapping
  public Todo creatoTodo(@Valid @RequestBody Todo todo){
    return todoService.createTodo(todo);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Todo> updateTodo(@PathVariable Long id, @Valid @RequestBody Todo todoDetails){

      Todo updatedTodo = todoService.updateTodo(id,todoDetails);
      return ResponseEntity.ok(updatedTodo);

  }


  
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteTodo(@PathVariable Long id){

      todoService.deleteTodo(id);
      return ResponseEntity.noContent().build();

  }


}
