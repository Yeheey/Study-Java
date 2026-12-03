package com.leetcode;

import java.util.*;

public class tree_DFS_BFS {
    /**
     * 二叉树 BFS / DFS 机试模板
     *
     * 固定演示树:
     *          1
     *        /   \
     *       2     3
     *      / \   /
     *     4   5 6
     *
     * BFS(层序)  : 1, 2, 3, 4, 5, 6
     * 前序 DFS   : 1, 2, 4, 5, 3, 6   (根-左-右)
     * 中序 DFS   : 4, 2, 5, 1, 6, 3   (左-根-右; 二叉搜索树中序 = 升序)
     * 后序 DFS   : 4, 5, 2, 6, 3, 1   (左-右-根; 常用于自底向上汇总)
     *
     * 复杂度: 时间 O(n), 空间 O(w)(BFS, w=最大层宽) / O(h)(DFS, h=树高, 递归栈)
     */
    
    
    /** BFS 展平输出（顺序 = 层序） */
    static List<Integer> bfs(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        
        if (root == null) {
            return list;
        }
        
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode cur = q.poll();       // 队首出队
            list.add(cur.val);
            if (cur.left != null) {
                q.offer(cur.left);// 先入左
            }
            if (cur.right != null) {
                q.offer(cur.right);// 再入右
            }
        }
        return list;
    }
    
    /* ==================== BFS：队列，逐层 ==================== */
    
    /** BFS 分层输出：OJ 常见需求（层数 / 每层和 / 最大层宽） */
    static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) return levels;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size();            // ★ 先定住本层节点数
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode cur = q.poll();
                if (cur != null) {
                    level.add(cur.val);
                }
                if (cur != null && cur.left != null) q.offer(cur.left);
                if (cur != null && cur.right != null) q.offer(cur.right);
            }
            levels.add(level);
        }
        return levels;
    }
    
    /** BFS 求最大层宽 / 最短深度：直接复用层序即可 */
    static int maxWidth(TreeNode root) {
        int w = 0;
        for (List<Integer> level : levelOrder(root)) w = Math.max(w, level.size());
        return w;
    }
    
    static void preOrder(TreeNode n, List<Integer> list) {
        if (n == null) return;
        list.add(n.val);                    // 根
        preOrder(n.left, list);             // 左
        preOrder(n.right, list);            // 右
    }
    
    /* ==================== DFS：递归 ==================== */
    
    static void inOrder(TreeNode n, List<Integer> list) {
        if (n == null) return;
        inOrder(n.left, list);              // 左
        list.add(n.val);                    // 根
        inOrder(n.right, list);             // 右
    }
    
    static void postOrder(TreeNode n, List<Integer> list) {
        if (n == null) return;
        postOrder(n.left, list);            // 左
        postOrder(n.right, list);           // 右
        list.add(n.val);                    // 根
    }
    
    /** 迭代前序：根出栈 → 压右 → 压左（栈是后进先出，所以先压右） */
    static List<Integer> preOrderIter(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if (root == null) return list;
        
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            list.add(cur.val);
            if (cur.right != null) stack.push(cur.right);
            if (cur.left != null) stack.push(cur.left);
        }
        return list;
    }
    
    /* ==================== DFS：迭代（栈，OJ 防深树爆栈） ==================== */
    
    /** 迭代中序：cur 一路向左压栈，出栈后转向右子树 */
    static List<Integer> inOrderIter(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {          // 一直压到最左叶子
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            list.add(cur.val);
            cur = cur.right;
        }
        return list;
    }
    
    /**
     * 迭代后序：左 -> 右 -> 根
     * 思路1：前序（根左右）改成 根右左，最后反转列表（最简单，机考首选）
     */
    static List<Integer> postOrderIter(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if (root == null) return list;
        
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            list.add(cur.val);
            // 前序是右、左；这里反过来，先压左，再压右，得到根 右 左
            if (cur.left != null) stack.push(cur.left);
            if (cur.right != null) stack.push(cur.right);
        }
        // 反转 → 左 右 根
        Collections.reverse(list);
        return list;
    }
    
    
    static TreeNode demoTree() {
        TreeNode r = new TreeNode(1);
        r.left = new TreeNode(2);
        r.right = new TreeNode(3);
        r.left.left = new TreeNode(4);
        r.left.right = new TreeNode(5);
        r.right.left = new TreeNode(6);
        return r;
    }
    
    /* ==================== 演示与自测 ==================== */
    static void check(String name, Object actual, Object expected) {
        if (!actual.equals(expected)) {
            System.out.println("FAIL " + name + ": 期望=" + expected + " 实际=" + actual);
            System.exit(1);
        }
        System.out.println("PASS " + name + " = " + actual);
    }
    
    public static void main(String[] args) {
        TreeNode root = demoTree();
        
        check("BFS 展平", bfs(root), Arrays.asList(1, 2, 3, 4, 5, 6));
        check("BFS 分层", levelOrder(root), Arrays.asList(Arrays.asList(1), Arrays.asList(2, 3), Arrays.asList(4, 5, 6)));
        check("BFS 最大层宽", maxWidth(root), 3);
        
        List<Integer> pre = new ArrayList<>(), in = new ArrayList<>(), post = new ArrayList<>();
        preOrder(root, pre);
        inOrder(root, in);
        postOrder(root, post);
        check("前序(递归)", pre, Arrays.asList(1, 2, 4, 5, 3, 6));
        check("中序(递归)", in, Arrays.asList(4, 2, 5, 1, 6, 3));
        check("后序(递归)", post, Arrays.asList(4, 5, 2, 6, 3, 1));
        
        // 迭代实现必须与递归一致（同一棵树）
        check("前序(迭代)==(递归)", preOrderIter(root), pre);
        check("中序(迭代)==(递归)", inOrderIter(root), in);
        
        // 边界：空树 / 单节点
        check("空树 BFS", bfs(null), new ArrayList<>());
        check("空树分层", levelOrder(null), new ArrayList<>());
        check("单节点 BFS", bfs(new TreeNode(7)), Arrays.asList(7));
        check("单节点前序迭代", preOrderIter(new TreeNode(7)), Arrays.asList(7));
        
        // BST 中序 = 升序（性质验证）
        TreeNode bst = new TreeNode(4);
        bst.left = new TreeNode(2);
        bst.right = new TreeNode(6);
        bst.left.left = new TreeNode(1);
        bst.left.right = new TreeNode(3);
        bst.right.left = new TreeNode(5);
        bst.right.right = new TreeNode(7);
        List<Integer> bstIn = new ArrayList<>();
        inOrder(bst, bstIn);
        check("BST 中序升序", bstIn, Arrays.asList(1, 2, 3, 4, 5, 6, 7));
        
        System.out.println("\n全部通过");
    }
    
    static class TreeNode {
        int val;
        TreeNode left, right;
        
        TreeNode(int v) {
            val = v;
        }
    }
}
