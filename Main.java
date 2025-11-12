// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.loadFromFile();

        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n=== Student Report Card System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search by Roll Number");
            System.out.println("4. Save Data");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Roll No: ");
                    int roll = Integer.parseInt(sc.nextLine());
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Marks1: ");
                    double m1 = Double.parseDouble(sc.nextLine());
                    System.out.print("Marks2: ");
                    double m2 = Double.parseDouble(sc.nextLine());
                    System.out.print("Marks3: ");
                    double m3 = Double.parseDouble(sc.nextLine());
                    Student s = new Student(roll, name, m1, m2, m3);
                    manager.addStudent(s);
                    break;

                case "2":
                    manager.viewAll();
                    break;

                case "3":
                    System.out.print("Enter roll number: ");
                    int r = Integer.parseInt(sc.nextLine());
                    manager.searchStudent(r);
                    break;

                case "4":
                    manager.saveToFile();
                    break;

                case "0":
                    manager.saveToFile();
                    exit = true;
                    System.out.println("👋 Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }
}
