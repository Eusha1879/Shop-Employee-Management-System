
package departmentstore.service;

import departmentstore.model.Employee;
import java.util.List;

public class SearchingService {


    public Employee binarySearch(List<Employee> employees,
                                 String name,
                                 int left,
                                 int right) {


        if (left > right) {
            return null;
        }


        int middle = (left + right) / 2;


        Employee employee = employees.get(middle);


        int result = name.compareToIgnoreCase(employee.getName());


        if (result == 0) {
            return employee;
        }


        if (result < 0) {
            return binarySearch(employees, name, left, middle - 1);
        }


        return binarySearch(employees, name, middle + 1, right);
    }
}

