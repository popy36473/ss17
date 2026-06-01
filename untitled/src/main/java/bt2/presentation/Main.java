package bt2.presentation;

import bt2.dao.TaskDAO;
import bt2.entity.Task;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final TaskDAO taskDAO = new TaskDAO();

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();

            try {
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addTask();
                        break;

                    case 2:
                        showTasks();
                        break;

                    case 3:
                        updateTaskStatus();
                        break;

                    case 4:
                        deleteTask();
                        break;

                    case 5:
                        searchTaskByName();
                        break;

                    case 6:
                        taskDAO.taskStatistics();
                        break;

                    case 0:
                        System.out.println("Exit program.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a number!");
                choice = -1;
            }

        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n========== TO-DO LIST MANAGEMENT MENU ==========");
        System.out.println("1. Add task");
        System.out.println("2. List tasks");
        System.out.println("3. Update task status");
        System.out.println("4. Delete task");
        System.out.println("5. Search task by name");
        System.out.println("6. Task statistics");
        System.out.println("0. Exit");
        System.out.println("================================================");
    }

    private static void addTask() {
        System.out.print("Enter task name: ");
        String taskName = sc.nextLine();

        System.out.print("Enter status completed/not completed: ");
        String status = sc.nextLine();

        if (taskName.trim().isEmpty() || status.trim().isEmpty()) {
            System.out.println("Task name and status cannot be empty!");
            return;
        }

        if (!isValidStatus(status)) {
            System.out.println("Status must be 'completed' or 'not completed'!");
            return;
        }

        Task task = new Task(taskName, status);

        boolean result = taskDAO.addTask(task);

        if (result) {
            System.out.println("Task added successfully!");
        } else {
            System.out.println("Failed to add task!");
        }
    }

    private static void showTasks() {
        List<Task> tasks = taskDAO.listTasks();

        System.out.println("\n================ TASK LIST ================");
        System.out.printf("%-5s %-30s %-20s%n", "ID", "Task name", "Status");
        System.out.println("----------------------------------------------------------");

        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void updateTaskStatus() {
        try {
            System.out.print("Enter task ID to update: ");
            int taskId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter new status completed/not completed: ");
            String status = sc.nextLine();

            if (status.trim().isEmpty()) {
                System.out.println("Status cannot be empty!");
                return;
            }

            if (!isValidStatus(status)) {
                System.out.println("Status must be 'completed' or 'not completed'!");
                return;
            }

            boolean result = taskDAO.updateTaskStatus(taskId, status);

            if (result) {
                System.out.println("Task status updated successfully!");
            } else {
                System.out.println("Failed to update task status!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Task ID must be a number!");
        }
    }

    private static void deleteTask() {
        try {
            System.out.print("Enter task ID to delete: ");
            int taskId = Integer.parseInt(sc.nextLine());

            boolean result = taskDAO.deleteTask(taskId);

            if (result) {
                System.out.println("Task deleted successfully!");
            } else {
                System.out.println("Failed to delete task!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Task ID must be a number!");
        }
    }

    private static void searchTaskByName() {
        System.out.print("Enter task name to search: ");
        String taskName = sc.nextLine();

        if (taskName.trim().isEmpty()) {
            System.out.println("Search keyword cannot be empty!");
            return;
        }

        List<Task> tasks = taskDAO.searchTaskByName(taskName);

        System.out.println("\n================ SEARCH RESULT ================");
        System.out.printf("%-5s %-30s %-20s%n", "ID", "Task name", "Status");
        System.out.println("----------------------------------------------------------");

        if (tasks.isEmpty()) {
            System.out.println("No matching tasks found.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static boolean isValidStatus(String status) {
        return status.equalsIgnoreCase("completed")
                || status.equalsIgnoreCase("not completed");
    }
}