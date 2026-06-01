import java.util.Scanner;

class AVLNode {
    int deadline;
    String orderId;
    int height;
    AVLNode left, right;

    AVLNode(int deadline, String orderId) {
        this.deadline = deadline;
        this.orderId = orderId;
        this.height = 1;
    }
}

public class FoodChainAVL {

    AVLNode root;
    static int orderCounter = 1;
    static String rotationInfo = "No rotations occurred.";

    int height(AVLNode node) {
        return (node == null) ? 0 : node.height;
    }

    int getBalance(AVLNode node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        rotationInfo = "LL Rotation";
        return x;
    }

    AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        rotationInfo = "RR Rotation";
        return y;
    }

    AVLNode insert(AVLNode node, int deadline, String orderId) {

        if (node == null)
            return new AVLNode(deadline, orderId);

        if (deadline < node.deadline)
            node.left = insert(node.left, deadline, orderId);
        else if (deadline > node.deadline)
            node.right = insert(node.right, deadline, orderId);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL
        if (balance > 1 && deadline < node.left.deadline)
            return rightRotate(node);

        // RR
        if (balance < -1 && deadline > node.right.deadline)
            return leftRotate(node);

        // LR
        if (balance > 1 && deadline > node.left.deadline) {
            rotationInfo = "LR Rotation";
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL
        if (balance < -1 && deadline < node.right.deadline) {
            rotationInfo = "RL Rotation";
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void displayTree(AVLNode node) {
        if (node == null)
            return;

        displayTree(node.left);

        System.out.println(node.deadline + "(bf=" + getBalance(node) + ")");

        displayTree(node.right);
    }

    void showTopK(AVLNode node, int k, int[] count) {

        if (node == null || count[0] >= k)
            return;

        showTopK(node.left, k, count);

        if (count[0] < k) {
            System.out.println(
                    node.orderId + " -> Deadline " + node.deadline);
            count[0]++;
        }

        showTopK(node.right, k, count);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FoodChainAVL tree = new FoodChainAVL();

        System.out.println("=== FoodChain AVL Tree - Real-time Order Urgency ===");
        System.out.println("Enter orders with deadline (HHMM, e.g, 1830 for 6:30 PM).");
        System.out.println("Smaller deadline = more urgent.");

        while (true) {

            System.out.println("\n--- MENU ---");
            System.out.println("1. Insert new order");
            System.out.println("2. Show top K urgent orders");
            System.out.println("3. Display full AVL tree");
            System.out.println("4. Exit");

            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter deadline (HHMM): ");
                    int deadline = sc.nextInt();

                    String orderId = "Order_" + orderCounter++;

                    rotationInfo = "No rotations occurred.";

                    System.out.println(
                            "Inserting: " + orderId +
                            " with deadline " + deadline);

                    tree.root = tree.insert(
                            tree.root,
                            deadline,
                            orderId);

                    System.out.println("Rotations that occurred:");
                    System.out.println(rotationInfo);

                    System.out.println("\nCurrent AVL Tree (ascending order, urgent first):");
                    tree.displayTree(tree.root);

                    break;

                case 2:

                    System.out.print("Enter K value: ");
                    int k = sc.nextInt();

                    System.out.println("\nTop " + k + " Urgent Orders:");

                    tree.showTopK(tree.root, k, new int[] { 0 });

                    break;

                case 3:

                    System.out.println("\nCurrent AVL Tree (ascending order, urgent first):");
                    tree.displayTree(tree.root);

                    break;

                case 4:

                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}