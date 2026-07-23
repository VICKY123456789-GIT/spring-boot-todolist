package com.todo.todolist.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.todo.todolist.entity.Todo;
import com.todo.todolist.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/todos")
public class TodoController 
{
   private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @PostMapping
    public Todo createTask(@RequestBody Todo todo) {
        return service.saveTask(todo);
    }

    @GetMapping
    public List<Todo> getAllTasks() {
        return service.getAllTasks();
    }

    @GetMapping("/{id}")
    public Todo getTask(@PathVariable Long id) {
        return service.getTaskById(id);
    }

    @PutMapping("/{id}")
    public Todo updateTask(
            @PathVariable Long id,
            @RequestBody Todo todo) {

        return service.updateTask(id, todo);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {

        service.deleteTask(id);

        return "Task Deleted Successfully";
    }
}
