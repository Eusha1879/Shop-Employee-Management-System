
package departmentstore.service;

import departmentstore.model.Employee;
import java.util.List;
import java.util.ArrayList;

public class SortingService {

    // Recursive Merge Sort
    public void mergeSort(List<Employee> employees) {

        // Stop when there is only one employee
        if (employees.size() <= 1) {
            return;
        }

        int middle = employees.size() / 2;

        List<Employee> left = new ArrayList<>();
        List<Employee> right = new ArrayList<>();

        // Put first half into left
        for (int i = 0; i < middle; i++) {
            left.add(employees.get(i));
        }

        // Put second half into right
        for (int i = middle; i < employees.size(); i++) {
            right.add(employees.get(i));
        }

        // Recursion: sort both halves
        mergeSort(left);
        mergeSort(right);

        // Combine both sorted halves
        merge(employees, left, right);
    }

    public void merge(List<Employee> employees,
                      List<Employee> left,
                      List<Employee> right) {

        int i = 0;
        int j = 0;
        int k = 0;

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

        // Copy remaining left employees
        while (i < left.size()) {
            employees.set(k, left.get(i));
            i++;
            k++;
        }

        // Copy remaining right employees
        while (j < right.size()) {
            employees.set(k, right.get(j));
            j++;
            k++;
        }
    }
}
