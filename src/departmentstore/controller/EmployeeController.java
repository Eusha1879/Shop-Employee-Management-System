
package departmentstore.controller;

import departmentstore.model.Employee;
import departmentstore.enums.Department;
import departmentstore.enums.ManagerType;

import java.util.List;

public class EmployeeController {

    public boolean addEmployee(List<Employee> employees,
                               List<Employee> newEmployees,
                               String name,
                               String manager,
                               String department) {

        // Check employee name
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid employee name!");
            return false;
        }

        // Remove extra spaces
        name = name.trim();

        // Allow spaces in enum choices
        manager = manager.trim().replace(" ", "_");
        department = department.trim().replace(" ", "_");

        boolean validManager = false;
        boolean validDepartment = false;

        // Check if manager type exists
        for (ManagerType type : ManagerType.values()) {

            if (type.name().equalsIgnoreCase(manager)) {
                validManager = true;
                manager = type.name();
                break;
            }
        }

        // Check if department exists
        for (Department dept : Department.values()) {

            if (dept.name().equalsIgnoreCase(department)) {
                validDepartment = true;
                department = dept.name();
                break;
            }
        }

        // Reject invalid information
        if (!validManager || !validDepartment) {
            System.out.println("Invalid manager type or department!");
            return false;
        }

        // Create a new employee
        Employee employee = new Employee(
                name,
                manager,
                department
        );

        // Add employee to main list
        employees.add(employee);

        // Keep track of newly registered employees
        newEmployees.add(employee);

        System.out.println("Employee added successfully!");

        return true;
    }
}
