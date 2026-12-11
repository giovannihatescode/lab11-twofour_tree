public class TwoFourTreeDriver {

    public static void main(String[] args) {

        TwoFourTree tree = new TwoFourTree();

        // Test values that trigger multiple node splits
        int[] keys = {
            10, 20, 30, 40, 50, 60, 70,
            80, 90, 5, 15, 25, 35
        };

        System.out.println("Inserting keys into 2-4 Tree...");

        for (int key : keys) {
            System.out.println("Inserting: " + key);
            tree.insert(key);
        }

        // Print the final tree in ascending order
        System.out.println("\nFinal Tree Traversals:");
        tree.inorder();

        // Expected result for verification
        System.out.println("\nExpected Inorder:");
        System.out.println("5 10 15 20 25 30 35 40 50 60 70 80 90");
    }
}