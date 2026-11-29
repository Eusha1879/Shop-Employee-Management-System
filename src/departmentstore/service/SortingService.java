
package departmentstore.service;

import departmentstore.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class SortingService {

    // Divide the list into smaller parts
    public void mergeSort(List<Employee> employees) {

        // Stop if the list has one or zero employees
        if (employees.size() <= 1) {
            return;
        }

        int middle = employees.size() / 2;

        List<Employee> left = new ArrayList<>();
        List<Employee> right = new ArrayList<>();

        // Add first half to the left list
        for (int i = 0; i < middle; i++) {
            left.add(employees.get(i));
        }

        // Add second half to the right list
        for (int i = middle; i < employees.size(); i++) {
            right.add(employees.get(i));
        }

        // Recursion
        mergeSort(left);
        mergeSort(right);

        // Combine the sorted lists
        merge(employees, left, right);
    }

    public void merge(List<Employee> employees,
                      List<Employee> left,
                      List<Employee> right) {

        int i = 0;
        int j = 0;
        int k = 0;

        // Compare names from both lists
        while (i < left.size() && j < right.size()) {

            String leftName = left.get(i).getName();
            String rightName = right.get(j).getName();

            if (leftName.compareToIgnoreCase(rightName) <= 0) {

                employees.set(k, left.get(i));
                i++;

            } else {

                employees.set(k, right.get(j));
                j++;
            }

            k++;
        }

        // Copy remaining employees from the left
        while (i < left.size()) {

            employees.set(k, left.get(i));
            i++;
            k++;
        }

        // Copy remaining employees from the right
        while (j < right.size()) {

            employees.set(k, right.get(j));
            j++;
            k++;
        }
    }
}
