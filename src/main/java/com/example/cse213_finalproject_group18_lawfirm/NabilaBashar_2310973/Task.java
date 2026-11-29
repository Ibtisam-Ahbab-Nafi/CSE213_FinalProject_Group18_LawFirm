package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973;

import java.time.LocalDate;

public class Task {
    private int taskId;
    private String title;
    private LocalDate dueDate;
    private String priority;
    private String status;

    public Task(int taskId, String title, LocalDate dueDate, String priority, String status) {
        this.taskId = taskId;
        this.title = title;
        this.dueDate = dueDate;
        this.priority = priority;
        this.status = status;
    }

    public void createTask() {
        System.out.println("Task created.");
    }

    public void assignTask() {
        System.out.println("Task assigned.");
    }

    public void updateStatus() {
        System.out.println("Task status updated.");
    }

    public void markComplete() {
        status = "Completed";
        System.out.println("Task marked as complete.");
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    @Override
    public String toString() {
        return "Task{" +
                "taskId=" + taskId +
                ", title='" + title + '\'' +
                ", dueDate=" + dueDate +
                ", priority='" + priority + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
