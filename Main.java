import java.util.Scanner;
import org.graphstream.graph.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GraphManager manager = new GraphManager();

        // Add Buildings
        manager.addBuilding(new Building("Library", 0, 0));
        manager.addBuilding(new Building("Cafeteria", 2, 1));
        manager.addBuilding(new Building("Lab", 4, 2));
        manager.addBuilding(new Building("Auditorium", 6, 3));

        // Connect Buildings
        manager.connectBuildings("Library", "Cafeteria", 2);
        manager.connectBuildings("Cafeteria", "Lab", 3);
        manager.connectBuildings("Lab", "Auditorium", 4);
        manager.connectBuildings("Library", "Lab", 5);

        // Show Graph
        manager.getGraph().display();

        while (true) {

            System.out.println("\n===== Smart Campus Navigation =====");
            System.out.println("1. Find Shortest Path");
            System.out.println("2. Add New Building");
            System.out.println("3. Add Road Between Buildings");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.println("\nAvailable Buildings:");

                for (Node n : manager.getGraph()) {
                    System.out.println(n.getId());
                }

                System.out.print("\nEnter Start Building: ");
                String start = sc.nextLine();

                System.out.print("Enter Destination Building: ");
                String end = sc.nextLine();

                if (manager.getGraph().getNode(start) == null ||
                    manager.getGraph().getNode(end) == null) {

                    System.out.println("Invalid building name!");

                } else {

                    PathFinder pf = new PathFinder(manager.getGraph());
                    pf.shortestPath(start, end);

                }

            }

            else if (choice == 2) {

                System.out.print("Enter new building name: ");
                String name = sc.nextLine();

                System.out.print("Enter x coordinate: ");
                double x = sc.nextDouble();

                System.out.print("Enter y coordinate: ");
                double y = sc.nextDouble();
                sc.nextLine();

                manager.addBuilding(new Building(name, x, y));

                System.out.println("Building added successfully!");

            }

            else if (choice == 3) {

                System.out.print("Enter first building: ");
                String b1 = sc.nextLine();

                System.out.print("Enter second building: ");
                String b2 = sc.nextLine();

                System.out.print("Enter distance: ");
                double distance = sc.nextDouble();
                sc.nextLine();

                if (manager.getGraph().getNode(b1) == null ||
                    manager.getGraph().getNode(b2) == null) {

                    System.out.println("One or both buildings do not exist!");

                } else {

                    manager.connectBuildings(b1, b2, distance);
                    System.out.println("Road added successfully!");

                }

            }

            else if (choice == 4) {

                System.out.println("Exiting program...");
                break;

            }

            else {

                System.out.println("Invalid choice. Try again.");

            }

        }

        sc.close();
    }
}