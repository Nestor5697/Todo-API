package com.example.demo.dto;

public class TodoDTO {

  private Long id;
  private String title;
  private String descripcion;
  private boolean completed;

  public TodoDTO() {
  }

  public TodoDTO(Long id, String title, String descripcion, boolean completed) {
    this.id = id;
    this.title = title;
    this.descripcion = descripcion;
    this.completed = completed;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  public boolean isCompleted() {
    return completed;
  }

  public void setCompleted(boolean completed) {
    this.completed = completed;
  }
}
