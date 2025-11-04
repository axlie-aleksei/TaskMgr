package com.example.axlie.taskmgr;

import jdk.jfr.BooleanFlag;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/taskmgr")
public class TaskController {
    TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> findAll() {
        return taskService.GetTask();
    }

    @DeleteMapping("/{id}")
    public void deleteTaskById(@PathVariable Long id) {
        taskService.deleteTaskById(id);
    }

    @PostMapping
    public Task addTask(@RequestBody Task task) {
        return taskService.addTask(task);
    }

//    @PutMapping("/add/{id}")
//    public void updateTask(@PathVariable Long id, @RequestBody Task task) {
//
//        List<Task> tasks = taskService.GetTask();
//
//        for (int i = 0; i < tasks.size(); i++) {
//            if(tasks.get(i).getId() == id) {
//                taskService.updateTask(task);
//            }
//
//        }
//
//    }

    @PutMapping("/update/{id}")
    public void updateTask(@PathVariable Long id, @RequestParam boolean done) {
        taskService.GetTask().stream().filter(task -> task.getId() == id).findFirst().ifPresent(task -> {
            task.setDone(done);
            taskService.addTask(task);
        });

    }

    @GetMapping("/id/{id}")
    public String GetById(@PathVariable Long id) {
        return Objects.requireNonNull(taskService.GetTask().stream().filter(task -> task.getId() == id).findAny().orElse(null)).toString();
    }

    @GetMapping("/done")
    public List<Task> IsDone(boolean done) {
        return taskService.GetTask().stream().filter(task -> task.isDone() == done).toList();
    }


}

