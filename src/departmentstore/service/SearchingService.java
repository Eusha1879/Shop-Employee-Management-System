
package departmentstore.service;

import departmentstore.model.Employee;
import java.util.List;

public class SearchingService {

    // Search for an employee using recursion
    public Employee binarySearch(List<Employee> employees,
                                 String name,
                                 int left,
                                 int right) {

        // Employee not found
        if (left > right) {
            return null;
        }

        // Find the middle position
        int middle = (left + right) / 2;

        Employee employee = employees.get(middle);

        // Compare employee names
        int result = name.compareToIgnoreCase(employee.getName());

        // Employee found
        if (result == 0) {
            return employee;
        }

        // Search left half
        if (result < 0) {

            return binarySearch(
                    employees,
                    name,
                    left,
                    middle - 1
            );
        }

        // Search right half
        return binarySearch(
                employees,
                name,
                middle + 1,
                right
        );
    }
}
