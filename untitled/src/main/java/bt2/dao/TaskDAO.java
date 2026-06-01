package bt2.dao;

import bt2.db.DBUtility;
import bt2.entity.Task;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {

    public boolean addTask(Task task) {
        boolean flag = false;

        Connection con = null;
        CallableStatement cstmt = null;

        try {
            con = DBUtility.openConnection();

            cstmt = con.prepareCall("CALL add_task(?, ?)");
            cstmt.setString(1, task.getTaskName());
            cstmt.setString(2, task.getStatus());

            cstmt.execute();
            flag = true;

        } catch (SQLException e) {
            System.out.println("Add task error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(null, cstmt, con);
        }

        return flag;
    }

    public List<Task> listTasks() {
        List<Task> list = new ArrayList<>();

        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT * FROM list_tasks()");

            while (rs.next()) {
                Task task = new Task();

                task.setId(rs.getInt("id"));
                task.setTaskName(rs.getString("task_name"));
                task.setStatus(rs.getString("status"));

                list.add(task);
            }

        } catch (SQLException e) {
            System.out.println("List tasks error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, stmt, con);
        }

        return list;
    }

    public boolean updateTaskStatus(int taskId, String status) {
        boolean flag = false;

        Connection con = null;
        CallableStatement cstmt = null;

        try {
            con = DBUtility.openConnection();

            cstmt = con.prepareCall("CALL update_task_status(?, ?)");
            cstmt.setInt(1, taskId);
            cstmt.setString(2, status);

            cstmt.execute();
            flag = true;

        } catch (SQLException e) {
            System.out.println("Update task status error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(null, cstmt, con);
        }

        return flag;
    }

    public boolean deleteTask(int taskId) {
        boolean flag = false;

        Connection con = null;
        CallableStatement cstmt = null;

        try {
            con = DBUtility.openConnection();

            cstmt = con.prepareCall("CALL delete_task(?)");
            cstmt.setInt(1, taskId);

            cstmt.execute();
            flag = true;

        } catch (SQLException e) {
            System.out.println("Delete task error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(null, cstmt, con);
        }

        return flag;
    }

    public List<Task> searchTaskByName(String taskName) {
        List<Task> list = new ArrayList<>();

        Connection con = null;
        CallableStatement cstmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            cstmt = con.prepareCall("SELECT * FROM search_task_by_name(?)");
            cstmt.setString(1, taskName);

            rs = cstmt.executeQuery();

            while (rs.next()) {
                Task task = new Task();

                task.setId(rs.getInt("id"));
                task.setTaskName(rs.getString("task_name"));
                task.setStatus(rs.getString("status"));

                list.add(task);
            }

        } catch (SQLException e) {
            System.out.println("Search task error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, cstmt, con);
        }

        return list;
    }

    public void taskStatistics() {
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT * FROM task_statistics()");

            System.out.println("\n========== TASK STATISTICS ==========");
            System.out.printf("%-20s %-10s%n", "Status", "Total");
            System.out.println("-------------------------------------");

            boolean hasData = false;

            while (rs.next()) {
                hasData = true;

                System.out.printf(
                        "%-20s %-10d%n",
                        rs.getString("status"),
                        rs.getLong("total")
                );
            }

            if (!hasData) {
                System.out.println("No data found.");
            }

        } catch (SQLException e) {
            System.out.println("Task statistics error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, stmt, con);
        }
    }
}