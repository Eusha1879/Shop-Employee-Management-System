
package departmentstore.service;

import departmentstore.model.Employee;
import departmentstore.tree.TreeNode;

import java.util.Queue;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

public class BinaryTreeService {

    private TreeNode root;

    // Constructor
    public BinaryTreeService() {
        root = null;
    }

    // Add an employee to the binary tree
    public void insert(Employee employee) {

        TreeNode newNode = new TreeNode(employee);

        // First employee becomes the root
        if (root == null) {
            root = newNode;
            return;
        }

        // Queue helps us visit nodes level by level
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {

            TreeNode current = queue.remove();

            // Fill left child first
            if (current.getLeft() == null) {

                current.setLeft(newNode);
                return;

            } else {
                queue.add(current.getLeft());
            }

            // Fill right child second
            if (current.getRight() == null) {

                current.setRight(newNode);
                return;

            } else {
                queue.add(current.getRight());
            }
        }
    }

    // Create a tree using the employee list
    public void buildTree(List<Employee> employees) {

        // Clear the old tree first
        root = null;

        // Add every employee
        for (Employee employee : employees) {
            insert(employee);
        }
    }

    // Get employees grouped by their tree levels
    public List<List<Employee>> getLevels() {

        List<List<Employee>> levels = new ArrayList<>();

        if (root == null) {
            return levels;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {

            int size = queue.size();

            List<Employee> currentLevel = new ArrayList<>();

            for (int i = 0; i < size; i++) {

                TreeNode current = queue.remove();

                currentLevel.add(current.getEmployee());

                // Visit left child
                if (current.getLeft() != null) {
                    queue.add(current.getLeft());
                }

                // Visit right child
                if (current.getRight() != null) {
                    queue.add(current.getRight());
                }
            }

            levels.add(currentLevel);
        }

        return levels;
    }

    // Count all nodes using recursion
    public int countNodes(TreeNode node) {

        if (node == null) {
            return 0;
        }

        int leftCount = countNodes(node.getLeft());
        int rightCount = countNodes(node.getRight());

        return 1 + leftCount + rightCount;
    }

    // Find the height using recursion
    public int findHeight(TreeNode node) {

        if (node == null) {
            return 0;
        }

        int leftHeight = findHeight(node.getLeft());
        int rightHeight = findHeight(node.getRight());

        return 1 + Math.max(leftHeight, rightHeight);
    }

    public int getTotalNodes() {
        return countNodes(root);
    }

    public int getHeight() {
        return findHeight(root);
    }
}
