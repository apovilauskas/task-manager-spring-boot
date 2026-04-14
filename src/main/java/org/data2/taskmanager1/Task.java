package org.data2.taskmanager1;

import lombok.Data;

import java.util.concurrent.atomic.AtomicInteger;

@Data
public class Task {

    private int id;
    private String description;
    private boolean status;

    public Task(){
    }

    public Task(int id, String description, boolean status) {
        this.id = id;
        this.description = description;
        this.status = status;
    }
}
