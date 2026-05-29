package com.mavenJava.BST;

public class BSTEx {
    static class Node{
        int data;
        Node left , right;

        Node(int value){
            data=value;
            left=right=null;
        }

    }
    Node root;
    //insert node
    Node insert(Node root, int value){
        if(root==null)
            return new Node(value);
        if(value<root.data){
            root.left=insert(root.left,value);
        }
        else if(value>root.data){
            root.right=insert(root.right,value);
        }
        return root;
    }

    //inorder(LRootR)
    void inorder(Node root){
        if(root!=null){
            inorder(root.left);
            System.out.println(root.data+"");
            inorder(root.right);
        }
    }

    //preorder(Root LR)
    void preorder(Node root){
        if(root!=null){
            System.out.println(root.data+"");
            preorder(root.left);
            preorder(root.right);
        }
    }
    //postorder(LRRoot)
    void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.println(root.data + "");

        }
    }
    //find smallest node
    int findMin(Node root){
        if(root.left==null)return root.data;
        return findMin(root.left);
    }
    //find largest node
    int findMax(Node root){
        if(root.right==null) return root.data;
        return findMax(root.right);
    }

    //search element
    boolean search(Node root , int key) {
        if (root == null) return false;
        if(root.data==key) return true;
        else if (key<root.data) {
            return  search(root.left,key);

        }
        else return search(root.right,key);
    }

    int countNodes(Node root){
        if(root==null) return 0;

        return 1+countNodes(root.left)+countNodes(root.right);
    }

}
