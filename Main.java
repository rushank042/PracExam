package com.mavenJava.BST;



import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BSTEx bst = new BSTEx();
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values)
            bst.root = bst.insert(bst.root, v);

        while (true) {
            System.out.println("\nBST Operations:");

            System.out.println("1. Inorder");
            System.out.println("2. Preorder");
            System.out.println("3. Postorder");
            System.out.println("4. Find Min");
            System.out.println("5. Find Max");
            System.out.println("6. Search");
            System.out.println("7. Count Nodes");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            switch (choice) {

                case 1:
                    if (bst.root == null) {
                        System.out.println("Tree is empty.");
                    } else {
                        System.out.println("Inorder:");
                        bst.inorder(bst.root);
                    }
                    break;
                case 2:
                    if (bst.root == null) {
                        System.out.println("Tree is empty.");
                    } else {
                        System.out.println("Preorder:");
                        bst.preorder(bst.root);
                    }
                    break;
                case 3:
                    if (bst.root == null) {
                        System.out.println("Tree is empty.");
                    } else {
                        System.out.println("Postorder:");
                        bst.postorder(bst.root);
                    }
                    break;
                case 4:
                    if (bst.root == null) {
                        System.out.println("Tree is empty.");
                    } else {
                        System.out.println("Min: " + bst.findMin(bst.root));
                    }
                    break;
                case 5:
                    if (bst.root == null) {
                        System.out.println("Tree is empty.");
                    } else {
                        System.out.println("Max: " + bst.findMax(bst.root));
                    }
                    break;
                case 6:
                    System.out.print("Enter value to search: ");
                    int key = sc.nextInt();
                    System.out.println(bst.search(bst.root, key) ? "Found" : "Not found");
                    break;
                case 7:
                    System.out.println("Node count: " + bst.countNodes(bst.root));
                    break;
                case 8:
                    sc.close();
                    System.out.println("Exiting.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

