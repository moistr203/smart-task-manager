package com.taskmanager;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskDao taskDao = new TaskDao();

    public static void main(String[] args) {
        System.out.println("=== Task Manager ===");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addTaskFlow();
                    break;
                case "2":
                    listTasksFlow();
                    break;
                case "3":
                    markTaskCompletedFlow();
                    break;
                case "4":
                    deleteTaskFlow();
                    break;
                case "5":
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n1. Add task");
        System.out.println("2. List all tasks");
        System.out.println("3. Mark task as completed");
        System.out.println("4. Delete task");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addTaskFlow() {
        System.out.print("Description: ");
        String description = scanner.nextLine().trim();

        System.out.print("Due date (YYYY-MM-DD): ");
        LocalDate dueDate = LocalDate.parse(scanner.nextLine().trim());

        System.out.print("Tag (school, work, etc.): ");
        String tag = scanner.nextLine().trim();

        Task task = new Task(description, dueDate, tag, false);
        int id = taskDao.addTask(task);

        if (id != -1) {
            task.setId(id);
            System.out.println("Task added with ID: " + id);
        } else {
            System.out.println("Failed to add task.");
        }
    }

    private static void listTasksFlow() {
        List<Task> tasks = taskDao.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (Task t : tasks) {
            System.out.println(t);
        }
    }

    private static void markTaskCompletedFlow() {
        System.out.print("Task ID to mark as completed: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        Task task = taskDao.getTaskById(id);
        if (task == null) {
            System.out.println("Task not found.");
            return;
        }

        task.setCompleted(true);
        taskDao.updateTask(task);
        System.out.println("Task marked as completed.");
    }

    private static void deleteTaskFlow() {
        System.out.print("Task ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        if (taskDao.deleteTask(id)) {
            System.out.println("Task deleted.");
        } else {
            System.out.println("Task not found.");
        }
    }
}
