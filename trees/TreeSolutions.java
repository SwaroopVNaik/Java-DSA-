package trees;

import java.util.*;

public class TreeSolutions {

    public static void main(String[] args) 
    {
        TreeNode root = createBinaryTree();
        // printTreeBadCode(root);
        // treeTraversal(root);

        int totalCount = getCountOfNodes(root);
        System.out.println("The toal Tree Nodes are : " + totalCount);

        int totalCountV2 = getCountOfNodesBadCode(root);
        System.out.println("The Total Tree Node Bad Count : " + totalCountV2);

        int key = 70;
        boolean found = getThekey(root, key);

        System.out.println("The Key is Found : " + found);

        int totalSum = getSumOfNodes(root);
        System.out.println("The Total Sum is : " + totalSum);

        int largestValue = getMax(root);
        System.out.println("The Max Value is : " + largestValue);

        int smallestValue = getMin(root);
        System.out.println("The Min Value is : " +  smallestValue);

    }

    public static void treeTraversal(TreeNode root)
    {
        // In - Order -> root get printed in middle
        System.out.println("In - Order -> root get printed in middle :");
        inOrderPrintTree(root);
        System.out.println();

        // Pre - Order -> Root get printed in middle
        System.out.println("Pre - Order -> Root get printed in middle :");
        preOrderPrintTree(root);
        System.out.println();

        // Post - Order -> Root get print in last
        System.out.println(" Post - Order -> Root get print in last :");
        postOrderPrintTree(root);
        System.out.println();
    }

    public static TreeNode createBinaryTree()
    {
        TreeNode root = new TreeNode(10);

        // Child Node of Root
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);

        // Level 2 

        // Child Of First left Child Of root
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);

        // Child Of First right Child of root
        root.right.left = new TreeNode(60);
        root.right.right = new TreeNode(70);

        return root;
    }

    public static void printTreeBadCode(TreeNode root)
    {
        System.out.println(root.data);

        System.out.println(root.left.data);
        System.out.println(root.right.data);

        System.out.println(root.left.left.data);
        System.out.println(root.left.right.data);


        System.out.println(root.right.left.data);
        System.out.println(root.right.right.data);
    }

    // Pre - Order
    public static void preOrderPrintTree(TreeNode root)
    {
        if(root == null)
        {
            return;
        }

        System.out.print(" " + root.data);

        preOrderPrintTree(root.left);
        preOrderPrintTree(root.right);
    }

    // Post - Order
    public static void postOrderPrintTree(TreeNode root)
    {
        if(root == null)
        {
            return;
        }

        postOrderPrintTree(root.left);
        postOrderPrintTree(root.right);

        System.out.print(" " + root.data);
    }

    // In - Order
    public static void inOrderPrintTree(TreeNode root)
    {
        if(root == null)
        {
            return;
        }

        inOrderPrintTree(root.left);
        System.out.print(" " + root.data);
        inOrderPrintTree(root.right);
    }

    public static int getCountOfNodes(TreeNode root)
    {
        if(root == null)
        {
            return 0;
        }

        int leftSubTreeCount = getCountOfNodes(root.left);
        int rightSubTreeCount = getCountOfNodes(root.right);

        int rootCount = 1;

        int totalCount = rootCount + leftSubTreeCount + rightSubTreeCount;

        return totalCount;
    }

    public static int getCountOfNodesBadCode(TreeNode root)
    {
        if(root == null) return 0;
        return getCountOfNodesBadCode(root.left) + getCountOfNodesBadCode(root.right) + 1;
    }

    public static boolean getThekey(TreeNode root, int key)
    {
        if(root == null )
        {
            return false;
        }

        if(root.data == key)
        {
            return true;
        }

        boolean foundLeft = getThekey(root.left, key);
        boolean foundRight = getThekey(root.right, key);

        boolean found = foundLeft || foundRight;

        return found;
    }

    public static int getSumOfNodes(TreeNode root)
    {
        if(root == null)
        {
            return 0;
        }

        int sumOfLeftNode = getSumOfNodes(root.left);
        int sumOfRightNode = getSumOfNodes(root.right);

        int total = sumOfLeftNode + sumOfRightNode + root.data;

        return total;

    }

    // Minimum Case : 
    // Finding minimum: When root == null, 
    // return Integer.MAX_VALUE because the null node should not win the minimum comparison.

    // Maximum Case :
    // Finding maximum: When root == null, 
    // return Integer.MIN_VALUE because the null node should not win the maximum comparison.

    public static int getMax(TreeNode root)
    {
        if(root == null)
        {
            return Integer.MIN_VALUE;
        }

        int leftMaxValue = getMax(root.left);
        int rightMaxValue = getMax(root.right);

        int MaxValueInrightAndLeft = Math.max(leftMaxValue, rightMaxValue);
        int MaxValue = Math.max(root.data, MaxValueInrightAndLeft);

        return MaxValue;
    }

    public static int getMin(TreeNode root)
    {
        if(root == null)
        {
            return Integer.MAX_VALUE;
        }

        int leftMinValue = getMin(root.left);
        int rightMinValue = getMin(root.right);

        int minValueInLeftAndRight = Math.min(leftMinValue, rightMinValue);

        int minValue = Math.min(root.data, minValueInLeftAndRight);

        return minValue;
    }



}
