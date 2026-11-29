
package departmentstore.tree;

import departmentstore.model.Employee;

public class TreeNode {

    // Employee stored inside this node
    private Employee employee;

    // Every node can have two children
    private TreeNode left;
    private TreeNode right;

    // Constructor
    public TreeNode(Employee employee) {
        this.employee = employee;
        this.left = null;
        this.right = null;
    }

    public Employee getEmployee() {
        return employee;
    }

    public TreeNode getLeft() {
        return left;
    }

    public TreeNode getRight() {
        return right;
    }

    public void setLeft(TreeNode left) {
        this.left = left;
    }

    public void setRight(TreeNode right) {
        this.right = right;
    }
}
