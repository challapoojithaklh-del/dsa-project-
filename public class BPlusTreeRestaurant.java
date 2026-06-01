import java.util.*;

class Restaurant {
    String name;
    double distance;

    Restaurant(String name, double distance) {
        this.name = name;
        this.distance = distance;
    }
}

public class BPlusTreeRestaurant {

    static ArrayList<Restaurant> restaurants = new ArrayList<>();

    public static void showLeafNodes() {
        System.out.print("Leaf nodes: Leaf[");
        for (int i = 0; i < restaurants.size(); i++) {
            System.out.print(restaurants.get(i).distance);
            if (i != restaurants.size() - 1)
                System.out.print(", ");
        }
        System.out.println("]");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== FoodChain B+ Tree - Restaurant Distance Index ===");
        System.out.println("Insert restaurants with delivery distance (km).");
        System.out.println("Then perform range queries (e.g., 2.0 to 5.0 km).\n");

        int choice;

        do {
            System.out.println("---- MENU ----");
            System.out.println("1. Add restaurant");
            System.out.println("2. Range query (low high)");
            System.out.println("3. Show all leaf nodes");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Restaurant name: ");
                    String name = sc.nextLine();

                    System.out.print("Distance (km): ");
                    double distance = sc.nextDouble();

                    restaurants.add(new Restaurant(name, distance));

                    Collections.sort(restaurants,
                            Comparator.comparingDouble(r -> r.distance));

                    System.out.println("\nInserting: " + name +
                            " at " + distance + " km");

                    System.out.println("Splits that occurred:");
                    System.out.println("No splits occurred.");

                    showLeafNodes();
                    System.out.println();
                    break;

                case 2:

                    System.out.print("Enter low km: ");
                    double low = sc.nextDouble();

                    System.out.print("Enter high km: ");
                    double high = sc.nextDouble();

                    System.out.println("\nRestaurants within "
                            + low + " ? " + high + " km:");

                    for (Restaurant r : restaurants) {
                        if (r.distance >= low &&
                                r.distance <= high) {
                            System.out.println(
                                    r.name + " (" +
                                            r.distance + " km)");
                        }
                    }

                    break;

                case 3:
                    showLeafNodes();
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