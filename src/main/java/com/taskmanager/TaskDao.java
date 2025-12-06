package com.taskmanager;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * The Data Access Object (DAO) for the Task entity.
 * Handles all CRUD operations for tasks.
 */
public class TaskDao {

    private final DatabaseManager dbManager;

    public TaskDao() {
        this.dbManager = DatabaseManager.getInstance();
    }

    // --- CREATE ---
    public int addTask(Task task) {
        String sql = "INSERT INTO tasks(description, due_date, tag, is_completed) VALUES(?, ?, ?, ?)";
        int taskId = -1;

        try (Connection conn = dbManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, task.getDescription());
            pstmt.setString(2, task.getDueDate().toString());
            pstmt.setString(3, task.getTag());
            pstmt.setBoolean(4, task.isCompleted());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                try (ResultSet keys = pstmt.getGeneratedKeys()) {
                    if (keys.next()) {
                        taskId = keys.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Error adding task: " + e.getMessage());
        }

        return taskId;
    }

    // --- READ by ID ---
    public Task getTaskById(int id) {
        String sql = "SELECT id, description, due_date, tag, is_completed FROM tasks WHERE id = ?";

        try (Connection conn = dbManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return createTaskFromResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving task: " + e.getMessage());
        }

        return null;
    }

    // --- READ ALL ---
    public List<Task> getAllTasks() {
        String sql = "SELECT id, description, due_date, tag, is_completed FROM tasks ORDER BY due_date ASC, id ASC";
        List<Task> tasks = new ArrayList<>();

        try (Connection conn = dbManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                tasks.add(createTaskFromResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving all tasks: " + e.getMessage());
        }

        return tasks;
    }

    // --- UPDATE ---
    public boolean updateTask(Task task) {
        String sql = "UPDATE tasks SET description = ?, due_date = ?, tag = ?, is_completed = ? WHERE id = ?";

        try (Connection conn = dbManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, task.getDescription());
            pstmt.setString(2, task.getDueDate().toString());
            pstmt.setString(3, task.getTag());
            pstmt.setBoolean(4, task.isCompleted());
            pstmt.setInt(5, task.getId());

            int rows = pstmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("Error updating task: " + e.getMessage());
            return false;
        }
    }

    // --- DELETE ---
    public boolean deleteTask(int id) {
        String sql = "DELETE FROM tasks WHERE id = ?";

        try (Connection conn = dbManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting task: " + e.getMessage());
            return false;
        }
    }

    // --- Utility to map DB rows to Task objects ---
    private Task createTaskFromResultSet(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String description = rs.getString("description");
        LocalDate dueDate = LocalDate.parse(rs.getString("due_date"));
        String tag = rs.getString("tag");
        boolean isCompleted = rs.getBoolean("is_completed");

        return new Task(id, description, dueDate, tag, isCompleted);
    }
}
