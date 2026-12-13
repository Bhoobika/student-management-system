
import java.util.ArrayList;
import java.io.*;

public class StudentManager {

    private ArrayList<Student> students;
    private final String FILE_NAME = "students.dat";

    public StudentManager() {
        students = loadStudents();
    }

    // Save student records to a file
    private void saveStudents() {

        try (ObjectOutputStream out =
                new ObjectOutputStream(
                    new FileOutputStream(FILE_NAME))) {

            out.writeObject(students);

        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    // Load student records from a file
    @SuppressWarnings("unchecked")
    private ArrayList<Student> loadStudents() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream in =
                new ObjectInputStream(
                    new FileInputStream(file))) {

            return (ArrayList<Student>) in.readObject();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading records: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Add student
    public boolean addStudent(Student student) {

        if (searchStudent(student.getStudentId()) != null) {
            System.out.println("Student ID already exists!");
            return false;
        }

        students.add(student);
        saveStudents();

        System.out.println("Student added successfully!");
        return true;
    }

    // Display students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n===== STUDENT RECORDS =====");

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Search student
    public Student searchStudent(int id) {

        for (Student student : students) {
            if (student.getStudentId() == id) {
                return student;
            }
        }

        return null;
    }

    // Update student
    public boolean updateStudent(int id, String name,
                                 int age, String department,
                                 double marks) {

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }

        student.setName(name);
        student.setAge(age);
        student.setDepartment(department);
        student.setMarks(marks);

        saveStudents();

        System.out.println("Student updated successfully!");
        return true;
    }

    // Delete student
    public boolean deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }

        students.remove(student);
        saveStudents();

        System.out.println("Student deleted successfully!");
        return true;
    }
}
