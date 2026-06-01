import java.util.Scanner;

class FenwickTree {
    private int[] bit;
    private int n;

    public FenwickTree(int size) {
        n = size;
        bit = new int[n + 1];
    }

    // Update operation
    public void update(int idx, int delta) {
        while (idx <= n) {
            bit[idx] += delta;
            idx += idx & (-idx);
        }
    }

    // Prefix Sum
    public int prefixSum(int idx) {
        int sum = 0;
        while (idx > 0) {
            sum += bit[idx];
            idx -= idx & (-idx);
        }
        return sum;
    }

    // Range Sum
    public int rangeSum(int left, int right) {
        return prefixSum(right) - prefixSum(left - 1);
    }

    public void displayPrefixSums() {
        System.out.println("\nPrefix Sums:");
        for (int i = 1; i <= n; i++) {
            System.out.println("Slot " + i + " : " + prefixSum(i) + " kg");
        }
    }
}

public class FoodChainInventory {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FenwickTree ft = new FenwickTree(12);

        String[] slots = {
                "9:00","9:30","10:00","10:30",
                "11:00","11:30","12:00","12:30",
                "1:00","1:30","2:00","2:30"
        };

        System.out.println("=== FoodChain Fenwick Tree - Real-time Inventory ===");

        System.out.println("Time slots:");
        for (int i = 0; i < 12; i++) {
            System.out.print((i + 1) + "-" + slots[i] + "  ");
        }
        System.out.println("\n(We use 30-min slots up to 12 slots)\n");

        int choice;

        do {
            System.out.println("\n---- MENU ----");
            System.out.println("1. Add usage (slot, kg)");
            System.out.println("2. Query total usage in slot range");
            System.out.println("3. Show prefix sums for all slots");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter slot number (1-12): ");
                    int slot = sc.nextInt();

                    System.out.print("Enter kg used: ");
                    int kg = sc.nextInt();

                    ft.update(slot, kg);

                    System.out.println(
                            "Adding " + kg + " kg to slot " + slot);
                    System.out.println(
                            "Updated slot " + slot + " with " + kg + " kg");
                    break;

                case 2:
                    System.out.print("Enter start slot: ");
                    int start = sc.nextInt();

                    System.out.print("Enter end slot: ");
                    int end = sc.nextInt();

                    int total = ft.rangeSum(start, end);

                    System.out.println(
                            "Total usage from slot " + start +
                                    " to slot " + end +
                                    " : " + total + " kg");

                    System.out.println(
                            "Time Complexity: O(log n) per query");
                    break;

                case 3:
                    ft.displayPrefixSums();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}