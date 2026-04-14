package org.data2.taskmanager1;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class TaskService {

    private final List<Task> tasks = new ArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    public List<Task> findAll() {
        return List.copyOf(tasks);
    }

    public void addTask(String description){
        if(description == null || description.isBlank())return;
        tasks.add(new Task(nextId.getAndIncrement(), description.trim(), false));
    }

    public void toggleTask(int id){
        Task task = findTaskById(id);
        if(task != null)task.setStatus(!task.isStatus());
    }

    public void deleteTask(int id){
        tasks.removeIf(task -> task.getId() == id);
    }

    private Task findTaskById(int id){
        for(Task t : tasks){
            if(t.getId() == id) return t;
        }
        return null;
    }

}
