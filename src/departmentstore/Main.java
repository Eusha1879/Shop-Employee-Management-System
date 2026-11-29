
package departmentstore;

import departmentstore.model.Employee;

import departmentstore.view.ConsoleView;
import departmentstore.controller.EmployeeController;

import departmentstore.service.FileService;
import departmentstore.service.SortingService;
import departmentstore.service.SearchingService;
import departmentstore.service.BinaryTreeService;

import departmentstore.enums.MenuOption;

import java.util.List;
import java.util.ArrayList;
import java.io.IOException;

public class
Main {

    public static void main(String[] args) {

        // STEP 1: Create service objects
        FileService fileService = new FileService();
        SortingService sortingService = new SortingService();
        SearchingService searchingService = new SearchingService();
        BinaryTreeService binaryTreeService = new BinaryTreeService();

        // STEP 2: Create Controller and View
        EmployeeController controller = new EmployeeController();
        ConsoleView view = new ConsoleView();

        // STEP 3: Create lists to store employees
        List<Employee> employees = new ArrayList<>();
        List<Employee> newEmployees = new ArrayList<>();

        // STEP 4: Welcome message
        view.showMessage("======================================");
        view.showMessage(" DEPARTMENT STORE EMPLOYEE MANAGEMENT ");
        view.showMessage("======================================");

        // STEP 5: Read the employee file
        String filename = view.readText(
                "Enter filename (or press Enter for default): "
        );

        // Use default file if no name is entered
        if (filename.trim().isEmpty()
                || filename.equalsIgnoreCase("Applicants_Form.txt")) {

            filename = "src/data/Applicants_Form.txt";
        }

        try {

            employees = fileService.readEmployees(filename);

            view.showMessage("File read successfully!");
            view.showMessage("Total employees: " + employees.size());

        } catch (IOException e) {

            view.showMessage("Error reading employee file!");
            view.showMessage(e.getMessage());
            return;
        }

        // STEP 6: Keep showing menu until user exits
        boolean running = true;

        while (running) {

            view.showMenu();

            int choice = view.readNumber("Enter your choice: ");

            // Convert choice into enum
            MenuOption option = MenuOption.fromNumber(choice);

            if (option == null) {
                view.showMessage("Invalid choice! Try again.");
                continue;
            }

            // STEP 7: Handle each menu option
            switch (option) {

                // OPTION 1: SORT
                case SORT:

                    sortingService.mergeSort(employees);

                    view.showMessage("Employees sorted alphabetically!");

                    view.showFirst20(employees);

                    break;

                // OPTION 2: SEARCH
                case SEARCH:

                    // Binary Search needs a sorted list
                    sortingService.mergeSort(employees);

                    String searchName = view.readText(
                            "Enter employee full name: "
                    );

                    Employee found = searchingService.binarySearch(
                            employees,
                            searchName.trim(),
                            0,
                            employees.size() - 1
                    );

                    view.showEmployee(found);

                    break;

                // OPTION 3: ADD NEW EMPLOYEE
                case ADD_RECORD:

                    String name = view.readText(
                            "Enter employee name: "
                    );

                    // Show valid manager types
                    view.showManagerTypes();

                    String manager = view.readText(
                            "Enter manager type: "
                    );

                    // Show valid departments
                    view.showDepartments();

                    String department = view.readText(
                            "Enter department: "
                    );

                    // Add employee using Controller
                    boolean added = controller.addEmployee(
                            employees,
                            newEmployees,
                            name,
                            manager,
                            department
                    );

                    if (added) {

                        // Sort list again after adding employee
                        sortingService.mergeSort(employees);

                        // Display all newly added employees
                        view.showNewEmployees(newEmployees);
                    }

                    break;

                // OPTION 4: BINARY TREE
                case BINARY_TREE:

                    if (employees.size() < 20) {

                        view.showMessage(
                                "At least 20 employees are required!"
                        );

                    } else {

                        // Build binary tree
                        binaryTreeService.buildTree(employees);

                        // Display hierarchy level by level
                        view.showTree(
                                binaryTreeService.getLevels()
                        );

                        // Display total nodes
                        view.showMessage(
                                "Total Nodes: "
                                        + binaryTreeService.getTotalNodes()
                        );

                        // Display tree height
                        view.showMessage(
                                "Tree Height: "
                                        + binaryTreeService.getHeight()
                        );
                    }

                    break;

                // OPTION 5: EXIT
                case EXIT:

                    view.showMessage("Thank you for using our system!");

                    running = false;

                    break;

                default:

                    view.showMessage("Invalid menu option!");
                    break;
            }
        }
    }
}
