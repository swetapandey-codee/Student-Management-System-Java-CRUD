 import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    // List to store all Student objects
    private List<Student> students = new ArrayList<>();

    // --- C: Create Operation ---
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("✅ Student added successfully.");
    }

    // --- R: Read Operation (All Students) ---
    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("❌ No students in the system.");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println(s); // Uses the overridden toString() method
        }
        System.out.println("--------------------\n");
    }

    // --- R: Read Operation (Single Student by ID) ---
    private Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null; // Return null if student is not found
    }

    // --- U: Update Operation ---
    public boolean updateStudent(int id, String newName, String newCourse) {
        Student studentToUpdate = findStudentById(id);
        if (studentToUpdate != null) {
            studentToUpdate.setName(newName);
            studentToUpdate.setCourse(newCourse);
            System.out.println("✅ Student ID " + id + " updated successfully.");
            return true;
        } else {
            System.out.println("❌ Student with ID " + id + " not found.");
            return false;
        }
    }

    // --- D: Delete Operation ---
    public boolean deleteStudent(int id) {
        Student studentToDelete = findStudentById(id);
        if (studentToDelete != null) {
            students.remove(studentToDelete);
            System.out.println("✅ Student ID " + id + " deleted successfully.");
            return true;
        } else {
            System.out.println("❌ Student with ID " + id + " not found.");
            return false;
        }
    }
}
