package com.huawei;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class v260909_2_ysy_extension_2 {
    /*
     *  力扣102.二叉树的层序遍历
     * 【二叉树BFS】给你二叉树的根节点 root ，返回其节点值的 层序遍历。（即逐层地，从左到右访问所有节点）。
     */
    
    public static List<List<TreeNode>> levelOrder(TreeNode root) {
        List<List<TreeNode>> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        
        while (!q.isEmpty()) {
            int size = q.size(); // 本层的节点数量
            List<TreeNode> tmp = new ArrayList<>(); // 这一层的节点
            
            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                if (node != null) {
                    tmp.add(node);
                }
                if (node != null && node.left != null) {
                    q.offer(node.left);
                }
                if (node != null && node.right != null) {
                    q.offer(node.right);
                }
            }
            
            res.add(tmp);
        }
        return res;
    }
    
    public static void main(String[] args) {
        // 从下往上构造
        TreeNode node9 = new TreeNode(9);
        TreeNode node15 = new TreeNode(15);
        TreeNode node7 = new TreeNode(7);
        TreeNode node20 = new TreeNode(20, node15, node7);
        TreeNode root = new TreeNode(3, node9, node20);
        // [[3],[9,20],[15,7]]
        System.out.println(levelOrder(root));
    }
    
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        
        TreeNode() {
        }
        
        TreeNode(int val) {
            this.val = val;
        }
        
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    
    
}
