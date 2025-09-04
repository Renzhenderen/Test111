import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) {
        val = x;
    }
}

class Solution {
    public boolean hasPathSum(TreeNode root, int sum) {
        // 空树返回false
        if (root == null) {
            return false;
        }
        
        // 如果是叶子节点，判断当前节点值是否等于剩余目标值
        if (root.left == null && root.right == null) {
            return root.val == sum;
        }
        
        // 递归检查左右子树，目标值减去当前节点值
        return hasPathSum(root.left, sum - root.val) || 
               hasPathSum(root.right, sum - root.val);
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine().trim();
        
        // 处理空树情况
        if (input.equals("{},0")) {
            System.out.println(false);
            return;
        }
        
        // 找到最后一个逗号的位置
        int lastComma = input.lastIndexOf(",");
        
        // 提取目标值
        int target = Integer.parseInt(input.substring(lastComma + 1).trim());
        
        // 提取树的字符串表示
        String treeStr = input.substring(0, lastComma).trim();
        
        // 去除大括号
        if (treeStr.startsWith("{")) {
            treeStr = treeStr.substring(1);
        }
        if (treeStr.endsWith("}")) {
            treeStr = treeStr.substring(0, treeStr.length() - 1);
        }
        
        // 构建二叉树
        TreeNode root = buildTree(treeStr);
        
        // 调用解决方案
        Solution solution = new Solution();
        boolean result = solution.hasPathSum(root, target);
        
        // 输出结果
        System.out.println(result);
    }
    
    // 根据层序遍历字符串构建二叉树
    private static TreeNode buildTree(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }
        
        String[] nodes = s.split(",");
        if (nodes.length == 0 || nodes[0].trim().equals("#") || nodes[0].trim().isEmpty()) {
            return null;
        }
        
        TreeNode root = new TreeNode(Integer.parseInt(nodes[0].trim()));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        int i = 1;
        while (!queue.isEmpty() && i < nodes.length) {
            TreeNode curr = queue.poll();
            
            // 处理左子节点
            if (i < nodes.length) {
                String val = nodes[i].trim();
                if (!val.equals("#") && !val.isEmpty()) {
                    curr.left = new TreeNode(Integer.parseInt(val));
                    queue.offer(curr.left);
                }
            }
            i++;
            
            // 处理右子节点
            if (i < nodes.length) {
                String val = nodes[i].trim();
                if (!val.equals("#") && !val.isEmpty()) {
                    curr.right = new TreeNode(Integer.parseInt(val));
                    queue.offer(curr.right);
                }
            }
            i++;
        }
        
        return root;
    }
}