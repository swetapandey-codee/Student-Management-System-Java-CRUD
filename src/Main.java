import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Scanner for user input
        Scanner scanner = new Scanner(System.in);
        // StudentManager instance to handle all logic
        StudentManager manager = new StudentManager();
        // Simple counter for unique Student IDs
        int nextId = 101;

        System.out.println("Welcome to the Student Management System!");

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add Student (Create)");
            System.out.println("2. View All Students (Read)");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            // Input handling
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1: // Add Student (Create)
                        System.out.print("Enter Student Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Student Course: ");
                        String course = scanner.nextLine();

                        Student newStudent = new Student(nextId++, name, course);
                        manager.addStudent(newStudent);
                        break;

                    case 2: // View All Students (Read)
                        manager.viewAllStudents();
                        break;

                    case 3: // Update Student
                        System.out.print("Enter Student ID to update: ");
                        if (scanner.hasNextInt()) {
                            int updateId = scanner.nextInt();
                            scanner.nextLine(); // Consume newline
                            System.out.print("Enter New Name: ");
                            String newName = scanner.nextLine();
                            System.out.print("Enter New Course: ");
                            String newCourse = scanner.nextLine();
                            manager.updateStudent(updateId, newName, newCourse);
                        } else {
                            System.out.println("Invalid ID format.");
                            scanner.nextLine(); // Consume invalid input
                        }
                        break;

                    case 4: // Delete Student
                        System.out.print("Enter Student ID to delete: ");
                        if (scanner.hasNextInt()) {
                            int deleteId = scanner.nextInt();
                            scanner.nextLine(); // Consume newline
                            manager.deleteStudent(deleteId);
                        } else {
                            System.out.println("Invalid ID format.");
                            scanner.nextLine(); // Consume invalid input
                        }
                        break;

                    case 5: // Exit
                        System.out.println("Exiting System. Goodbye!");
                        scanner.close();
                        return; // Exit the main method

                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Consume the invalid input
            }
        }
    }
}