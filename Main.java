
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice = 0;

        System.out.println("==================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("==================================");

        while (choice != 6) {

            System.out.println("\n1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            try {
                System.out.print("\nEnter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine().trim();

                        if (name.isEmpty()) {
                            throw new IllegalArgumentException(
                                "Name cannot be empty."
                            );
                        }

                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine().trim();

                        if (department.isEmpty()) {
                            throw new IllegalArgumentException(
                                "Department cannot be empty."
                            );
                        }

                        System.out.print("Enter Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());

                        if (id <= 0 || age <= 0 || age > 120
                                || marks < 0 || marks > 100) {
                            throw new IllegalArgumentException(
                                "Invalid student details."
                            );
                        }

                        Student student = new Student(
                            id, name, age, department, marks
                        );

                        manager.addStudent(student);
                        break;

                    case 2:
                        manager.displayStudents();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int searchId =
                            Integer.parseInt(sc.nextLine());

                        Student found =
                            manager.searchStudent(searchId);

                        if (found != null) {
                            found.displayStudent();
                        } else {
                            System.out.println("Student not found!");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Student ID to update: ");
                        int updateId =
                            Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine().trim();

                        System.out.print("Enter New Age: ");
                        int newAge =
                            Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Department: ");
                        String newDepartment = sc.nextLine().trim();

                        System.out.print("Enter New Marks: ");
                        double newMarks =
                            Double.parseDouble(sc.nextLine());

                        if (newName.isEmpty() ||
                                newDepartment.isEmpty() ||
                                newAge <= 0 || newAge > 120 ||
                                newMarks < 0 || newMarks > 100) {
                            throw new IllegalArgumentException(
                                "Invalid updated details."
                            );
                        }

                        manager.updateStudent(
                            updateId, newName, newAge,
                            newDepartment, newMarks
                        );
                        break;

                    case 5:
                        System.out.print("Enter Student ID to delete: ");
                        int deleteId =
                            Integer.parseInt(sc.nextLine());

                        manager.deleteStudent(deleteId);
                        break;

                    case 6:
                        System.out.println(
                            "Thank you for using Student Management System!"
                        );
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println(
                    "Error: Please enter a valid number."
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        sc.close();
    }
}
