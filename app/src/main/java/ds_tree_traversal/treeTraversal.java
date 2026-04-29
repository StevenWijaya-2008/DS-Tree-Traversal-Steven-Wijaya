package ds_tree_traversal;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;

public class treeTraversal {
    static class ItemNode {
        String name;
        List<ItemNode> children;

        ItemNode(String name) {
            this.name = name;
            this.children = new ArrayList<>();
        }

        void addChild(ItemNode child) {
            children.add(child);
        }
    }

    static void printLeaves(ItemNode root) {
        if (root == null) return;

        Queue<ItemNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            ItemNode node = queue.poll();

            if (node.children.isEmpty()) {
                System.out.print(node.name + " ");
            }

            for (ItemNode child : node.children) {
                queue.add(child);
            }
        }
    }


    static void printLevel(ItemNode node, int currentLevel, int targetLevel, StringBuilder result) {
        if (node == null) return;

        if (currentLevel == targetLevel) {
            result.append(node.name).append(" ");
        }
        if (currentLevel < targetLevel) {
            for (ItemNode child : node.children) {
                printLevel(child, currentLevel + 1, targetLevel, result);
            }
        }
    }

    static ItemNode ExampleTree() {
        ItemNode a = new ItemNode("a");
        ItemNode b = new ItemNode("b");
        ItemNode c = new ItemNode("c");
        ItemNode d = new ItemNode("d");
        ItemNode e = new ItemNode("e");
        ItemNode f = new ItemNode("f");
        ItemNode g = new ItemNode("g");
        ItemNode h = new ItemNode("h");
        ItemNode i = new ItemNode("i");
        ItemNode j = new ItemNode("j");
        ItemNode k = new ItemNode("k");
        ItemNode l = new ItemNode("l");

        a.addChild(b);
        a.addChild(c);
        a.addChild(d);
        a.addChild(e);
        a.addChild(f);
        b.addChild(g);
        b.addChild(h);
        c.addChild(i);
        d.addChild(j);
        e.addChild(k);
        h.addChild(l);
        return a;
    }

    public static void main(String[] args) {
        ItemNode root = ExampleTree();

        System.out.println("Leaves of the tree:");
        StringBuilder leaves = new StringBuilder();
        printLeaves(root);
        System.out.println(leaves.toString().trim());

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the level to print: ");
        int level = scanner.nextInt();

        StringBuilder result = new StringBuilder();
        printLevel(root, 0, level, result);
        System.out.println("Nodes at level " + level + ": " + result.toString().trim());

        scanner.close();
    }
}
