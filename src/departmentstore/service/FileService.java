
package departmentstore.service;

import departmentstore.model.Employee;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileService {

    public List<Employee> readEmployees(String filename) throws IOException {

        List<Employee> employees = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(filename));

        // Skip the first line because it contains headings
        reader.readLine();

        String line;

        // Read the file one line at a time
        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",", -1);

            // Make sure the row has all required columns
            if (data.length >= 9) {

                String firstName = data[0].trim();
                String lastName = data[1].trim();

                String name = firstName + " " + lastName;

                String department = data[5].trim();

                // Job title is used as the initial role information
                String managerType = data[7].trim();

                Employee employee = new Employee(
                        name,
                        managerType,
                        department
                );

                employees.add(employee);
            }
        }

        reader.close();

        return employees;
    }
}
