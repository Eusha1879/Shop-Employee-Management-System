
package departmentstore;

import departmentstore.model.Employee;
import departmentstore.service.FileService;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        FileService fileService = new FileService();

        try {
            List<Employee> employees = fileService.readEmployees(
                    "src/departmentstore/data/Applicants_Form.txt"
            );

            System.out.println("File read successfully!");
            System.out.println("Total employees: " + employees.size());

            for (int i = 0; i < Math.min(5, employees.size()); i++) {
                System.out.println(employees.get(i));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
