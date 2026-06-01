package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Todo;
import com.example.demo.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.dto.TodoDTO;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TodoService {

  private final TodoRepository todoRepository;

  @Autowired
  public TodoService(TodoRepository todoRepository) {
    this.todoRepository = todoRepository;
  }

  public  List<TodoDTO> getAllTodos(){
    List<Todo> todos= todoRepository.findAll();
    return todos.stream()
            .map(todo -> new TodoDTO(todo.getId(), todo.getTitle(), todo.getDescription(), todo.isCompleted()))
            .collect(Collectors.toList());
  }

  public Optional<Todo> getTodoById(Long id){
    return todoRepository.findById(id);
  }

  public Todo createTodo(Todo todo){
    return todoRepository.save(todo);
  }

  public Todo updateTodo(Long id, Todo todoDetails){
    return todoRepository.findById(id).map(existingTodo -> {
      existingTodo.setTitle(todoDetails.getTitle());
      existingTodo.setDescription(todoDetails.getDescription());
      existingTodo.setCompleted(todoDetails.isCompleted());
      return todoRepository.save(existingTodo);
    }).orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con el id: " + id));
  }

  public void deleteTodo(Long id){
    Todo todo = todoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con el id: " + id));
    todoRepository.delete(todo);
  }

  public List<Todo> getTodoByCompleted(boolean completed){
    return todoRepository.findByCompleted(completed);
  }

}
