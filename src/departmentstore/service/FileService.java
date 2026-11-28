
package departmentstore.service;

import departmentstore.model.Employee;
import java.io.*;
import java.util.*;

public class FileService {

    public List<Employee> readEmployees(String filename) throws IOException {
        List<Employee> employees = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            reader.readLine(); // Skip CSV header

            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length >= 9) {
                    String name = data[0].trim() + " " + data[1].trim();
                    String department = data[5].trim();
                    String managerType = data[7].trim();

                    employees.add(new Employee(name, managerType, department));
                }
            }
        }
        return employees;
    }
}
