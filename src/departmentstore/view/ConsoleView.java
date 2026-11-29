
package departmentstore.view;

import departmentstore.model.Employee;
import departmentstore.enums.Department;
import departmentstore.enums.ManagerType;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {

    // Scanner reads user input
    private Scanner scanner;

    public ConsoleView() {
        scanner = new Scanner(System.in);
    }

    // Display main menu
    public void showMenu() {

        System.out.println();
        System.out.println("===== DEPARTMENT STORE SYSTEM =====");
        System.out.println("1. SORT Employees");
        System.out.println("2. SEARCH Employee");
        System.out.println("3. ADD RECORD");
        System.out.println("4. CREATE BINARY TREE");
        System.out.println("5. EXIT");
        System.out.println("==================================");
    }


    public String readText(String message) {

        System.out.print(message);
        return scanner.nextLine();
    }


    public int readNumber(String message) {

        System.out.print(message);
        String input = scanner.nextLine();

        try {
            return Integer.parseInt(input);

        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Show first 20 employees
    public void showFirst20(List<Employee> employees) {

        System.out.println();
        System.out.println("===== FIRST 20 EMPLOYEES =====");

        for (int i = 0; i < 20 && i < employees.size(); i++) {

            System.out.println(
                    (i + 1) + ". " + employees.get(i)
            );
        }
    }

    // Display employee search result
    public void showEmployee(Employee employee) {

        if (employee == null) {

            System.out.println("Employee not found!");

        } else {

            System.out.println("Employee found!");
            System.out.println("Name: " + employee.getName());
            System.out.println("Manager Type: " + employee.getManagerType());
            System.out.println("Department: " + employee.getDepartment());
        }
    }

    // Display available manager types
    public void showManagerTypes() {

        System.out.println();
        System.out.println("Available Manager Types:");

        for (ManagerType type : ManagerType.values()) {
            System.out.println("- " + type.name());
        }
    }

    // Display available departments
    public void showDepartments() {

        System.out.println();
        System.out.println("Available Departments:");

        for (Department department : Department.values()) {
            System.out.println("- " + department.name());
        }
    }

    // Show newly added employees
    public void showNewEmployees(List<Employee> newEmployees) {

        System.out.println();
        System.out.println("===== NEW EMPLOYEE RECORDS =====");

        if (newEmployees.isEmpty()) {
            System.out.println("No new employees added.");
            return;
        }

        for (Employee employee : newEmployees) {
            System.out.println(employee);
        }
    }

    // Display the binary tree hierarchy
    public void showTree(List<List<Employee>> levels) {

        System.out.println();
        System.out.println("===== EMPLOYEE BINARY TREE =====");

        for (int i = 0; i < levels.size(); i++) {

            System.out.println("Level " + (i + 1) + ":");

            for (Employee employee : levels.get(i)) {
                System.out.println(employee);
            }
        }
    }

    // Display a simple message
    public void showMessage(String message) {

        System.out.println(message);
    }
}
