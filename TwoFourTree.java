import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class TwoFourNode {
    List<Integer> keys;
    List<TwoFourNode> children;
    TwoFourNode parent;

    public TwoFourNode() {
        keys = new ArrayList<>();
        children = new ArrayList<>();
        parent = null;
    }

    // Check if the node is a leaf
    public boolean isLeaf() {
        return children.isEmpty();
    }

    // Check if the node is full
    public boolean isFull() {
        return keys.size() == 3;
    }

    // Return the number of keys
    public int keyCount() {
        return keys.size();
    }

    // Find the correct child
    public TwoFourNode getNextChild(int key) {
        int i = 0;

        while (i < keys.size() && key > keys.get(i)) {
            i++;
        }

        return children.get(i);
    }

    // Insert and sort the keys
    public void insertKey(int key) {
        keys.add(key);
        Collections.sort(keys);
    }
}

public class TwoFourTree {

    private TwoFourNode root;

    public TwoFourTree() {
        root = new TwoFourNode();
    }

    // Public insertion method
    public void insert(int key) {
        insert(root, key);
    }

    // Find the correct leaf node
    private void insert(TwoFourNode node, int key) {

        while (!node.isLeaf()) {
            node = node.getNextChild(key);
        }

        node.insertKey(key);

        // Split overflowing nodes
        while (node != null && node.keys.size() > 3) {
            split(node);
            node = node.parent;
        }
    }

    // Split a node containing four keys
    private void split(TwoFourNode node) {

        System.out.println("Splitting node with keys: "
                + node.keys);

        int middleKey = node.keys.get(2);

        TwoFourNode right = new TwoFourNode();

        // Move the larger keys to the right node
        while (node.keys.size() > 3) {
            right.keys.add(node.keys.remove(3));
        }

        // Remove the promoted key
        node.keys.remove(2);

        // Move children to the right node
        while (node.children.size() > 3) {
            TwoFourNode child = node.children.remove(3);
            right.children.add(child);
            child.parent = right;
        }

        // Create a new root if necessary
        if (node.parent == null) {
            TwoFourNode newRoot = new TwoFourNode();

            newRoot.keys.add(middleKey);
            newRoot.children.add(node);
            newRoot.children.add(right);

            node.parent = newRoot;
            right.parent = newRoot;

            root = newRoot;
        } else {

            // Promote the middle key to the parent
            TwoFourNode parent = node.parent;
            int index = parent.children.indexOf(node);

            parent.keys.add(index, middleKey);
            parent.children.add(index + 1, right);

            right.parent = parent;
        }
    }

    // Start inorder traversal
    public void inorder() {
        System.out.print("Inorder: ");
        inorder(root);
        System.out.println();
    }

    // Print all keys in ascending order
    private void inorder(TwoFourNode node) {

        if (node == null) {
            return;
        }

        int i;

        for (i = 0; i < node.keys.size(); i++) {

            if (!node.isLeaf()) {
                inorder(node.children.get(i));
            }

            System.out.print(node.keys.get(i) + " ");
        }

        if (!node.isLeaf()) {
            inorder(node.children.get(i));
        }
    }
}