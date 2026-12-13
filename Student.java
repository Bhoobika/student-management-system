
public class Student extends Person {

    private static final long serialVersionUID = 1L;

    private int studentId;
    private String department;
    private double marks;

    public Student(int studentId, String name, int age,
                   String department, double marks) {

        super(name, age);

        this.studentId = studentId;
        this.department = department;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getDepartment() {
        return department;
    }

    public double getMarks() {
        return marks;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void displayStudent() {
        System.out.println("--------------------------------");
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + getName());
        System.out.println("Age        : " + getAge());
        System.out.println("Department : " + department);
        System.out.println("Marks      : " + marks);
        System.out.println("--------------------------------");
    }
}
