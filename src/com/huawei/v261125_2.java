package com.huawei;

import java.util.*;

public class v261125_2 {
    /*
    【26.11.25-2】【魔法树能量收集】--【二叉树建树+DFS】
    题目描述
    魔法树的树上每个节点含有能量，现给定一个能量值，请找出所有路径，从根到叶子的节点值之和等于目标能量值。
    魔法树为二叉树，能量数值为整数（可正可负）；魔法树按层序遍历序列化，其中 # 表示空节点（null），例如 [5, 4, 8, 11, #, 13, 4, 7, 2, #, #, 5, 1]
    查找目标值22，符合条件的路径有两条：[5, 4, 11, 2]（和为22）和 [5, 8, 4, 5]（和为22），输出 [[5, 4, 11, 2], [5, 8, 4, 5]]。
    
    输入描述
    输入包括两部分：按层序遍历序列化的二叉树数组（空节点以 # 表示）与目标能量值整数。
    
    输出描述
    返回所有从根节点到叶子节点、且路径节点能量之和等于目标能量值的路径列表。如果有多条路径，按从左到右遍历顺序依次输出。
    
    数据范围
    • 树的节点数量不超过 100，节点值范围 -10000 到 10000，目标能量值范围 -10000 到 10000；
    • 用例保证输入格式正确。
*/
    // 建树
    static TreeNode build(String[] arr) {
        if (arr.length == 0 || arr[0].equals("#")) {
            return null;
        }
        
        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int idx = 1;
        int len = arr.length;
        
        while (!q.isEmpty() && idx < len) {
            TreeNode curNode = q.poll();
            if (!arr[idx].equals("#") && idx < len && curNode != null) {
                curNode.left = new TreeNode(Integer.parseInt(arr[idx]));
                q.offer(curNode.left);
            }
            idx++;
            if (!arr[idx].equals("#") && idx < len && curNode != null) {
                curNode.right = new TreeNode(Integer.parseInt(arr[idx]));
                q.offer(curNode.right);
            }
            idx++;
        }
        
        return root;
    }
    
    static void dfs(TreeNode node, List<Integer> path, List<List<Integer>> res, int target, int curSum) {
        if (node == null ) {
            return;
        }
        
        path.add(node.val);
        curSum += node.val;
        
        if (node.left == null && node.right == null) {
            // 提前收集答案
            if (curSum == target) {
                res.add(new ArrayList<>(path));
                path.remove(path.size() - 1);
                return;
            }
        }
        
        dfs(node.left, path, res, target, curSum);
        dfs(node.right, path, res, target, curSum);
        
        // 回溯
        path.remove(path.size() - 1);
        curSum -= node.val;
    }
    
    public static List<List<Integer>> solve(String str, int target) {
        if (str == null || str.isEmpty()) {
            return new ArrayList<>();
        }
        
        // 先建树
        String[] arr = str.split(",");
        TreeNode root = build(arr);
        
        // 深度搜索
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        dfs(root, path, res, target, 0);
        return res;
    }
    
    static void main() {
        String str = "5,4,8,11,#,13,4,7,2,#,#,5,1";
        int t = 22;
        // [[5,4,11,2],[5,8,4,5]]
        System.out.println(solve(str, t));
        
        String str1 = "1,2,3,#,2,#,1";
        int t1 = 5;
        // [[1,2,2],[1,3,1]]
        System.out.println(solve(str1, t1));
        
        String str2 = "1";
        int t2 = 1;
        // [[1]]
        System.out.println(solve(str2, t2));
    }
    
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        
        TreeNode(int val) {
            this.val = val;
        }
        
        TreeNode() {
        }
        
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    
}
