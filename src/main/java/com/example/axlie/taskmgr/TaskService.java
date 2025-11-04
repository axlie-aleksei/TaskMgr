package com.example.axlie.taskmgr;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TaskService {
    TaksRepository taksRepository;

    public TaskService(TaksRepository taksRepository) {
        this.taksRepository = taksRepository;
    }

    public List<Task> GetTask() {
        return taksRepository.findAll();
    }

    public void deleteTaskById(Long id) {
        taksRepository.deleteById(id);
    }

    public Task addTask(Task task) {
        return taksRepository.save(task);
    }


}

