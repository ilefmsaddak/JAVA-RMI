package tn.utm.rmi.part4.interfaces;

import java.io.Serializable;

public class TaskData implements Serializable {
    public String title;
    public String description;
    public int priority; // 1=LOW, 2=MEDIUM, 3=HIGH

    public TaskData(String title, String description, int priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
    }
}
