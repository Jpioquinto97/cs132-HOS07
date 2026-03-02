package com.mycompany.app;

public class App {
    public static void main(String[] args) {
        TaskManager<Task> taskManager = new TaskManager<>(5);
        taskManager.addTask(new Task("Submit project", TaskPriority.HIGH));
        taskManager.addTask(new Task("Read chapter 12", TaskPriority.MEDIUM));
        taskManager.addTask(new Task("Review notes", TaskPriority.LOW));
        System.out.println("=== Task List ===");
        taskManager.showAllTasks();
    }
}

enum TaskPriority {
    LOW, MEDIUM, HIGH;
    
    @Override
    public String toString() {
        String name = name();
        return name.charAt(0) + name.substring(1).toLowerCase();
    }
}

class Task {
    private String name;
    private TaskPriority priority;
    
    public Task(String name, TaskPriority priority) {
        this.name = name;
        this.priority = priority;
    }
    
    public String getName() {
        return name;
    }
    
    public TaskPriority getPriority() {
        return priority;
    }
    
    @Override
    public String toString() {
        return "Task: " + name + " | Priority: " + priority;
    }
}

class TaskManager<T> {
    private Object[] tasks;
    private int size;
    
    public TaskManager(int capacity) {
        tasks = new Object[capacity];
        size = 0;
    }
    
    public void addTask(T task) {
        if (size < tasks.length) {
            tasks[size] = task;
            size++;
            System.out.println("Task added: " + task);
        } else {
            System.out.println("Task manager is full. Cannot add more tasks.");
        }
    }
    
    @SuppressWarnings("unchecked")
    public void showAllTasks() {
        if (size == 0) {
            System.out.println("No tasks to display.");
            return;
        }
        
        for (int i = 0; i < size; i++) {
            T task = (T) tasks[i];
            System.out.println((i + 1) + ". " + task);
        }
    }
}