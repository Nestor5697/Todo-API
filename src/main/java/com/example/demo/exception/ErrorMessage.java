package com.example.demo.exception;

import java.time.LocalDateTime;
public class ErrorMessage {

  private LocalDateTime timestamp;
  private int status;
  private  String error;
  private  String message;
  private  String patch;

  public ErrorMessage(LocalDateTime timestamp, int status, String error, String message, String patch) {
    this.timestamp = timestamp;
    this.status = status;
    this.error = error;
    this.message = message;
    this.patch = patch;
  }

  public LocalDateTime getTimestamp() {
    return timestamp;
  }

  public int getStatus() {
    return status;
  }

  public String getError() {
    return error;
  }

  public String getMessage() {
    return message;
  }

  public String getPatch() {
    return patch;
  }
}
