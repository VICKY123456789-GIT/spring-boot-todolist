package com.todo.todolist.service;

import org.springframework.stereotype.Service;

import com.todo.todolist.entity.Todo;
import com.todo.todolist.repository.TodoRepository;

import java.util.List;
@Service
public class TodoService 
{
     private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    public Todo saveTask(Todo todo) {
        return repository.save(todo);
    }

    public List<Todo> getAllTasks() {
        return repository.findAll();
    }

    public Todo getTaskById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Todo updateTask(Long id, Todo updatedTask) {

        Todo todo = repository.findById(id).orElse(null);

        if(todo != null){
            todo.setTitle(updatedTask.getTitle());
            todo.setDescription(updatedTask.getDescription());
            todo.setCompleted(updatedTask.isCompleted());

            return repository.save(todo);
        }

        return null;
    }

    public void deleteTask(Long id) {
        repository.deleteById(id);
    }
}
