import java.io.*;
import java.util.*;

public class StudentManagementSystem {

    private List<Student> students;
    private final String FILE_NAME = "students.dat";

    public StudentManagementSystem() {
        students = new ArrayList<>();
        loadFromFile();
    }

    // Add Student
    public void addStudent(Student student) {
        students.add(student);
        saveToFile();
        System.out.println("Student added successfully!");
    }

    // Remove Student
    public void removeStudent(int rollNumber) {
        boolean removed = students.removeIf(s -> s.getRollNumber() == rollNumber);

        if (removed) {
            saveToFile();
            System.out.println("Student removed successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Search Student
    public Student searchStudent(int rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNumber) {
                return s;
            }
        }
        return null;
    }

    // Display All Students
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Save to File
    private void saveToFile() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(students);

        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    // Load from File
    private void loadFromFile() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            students = (List<Student>) ois.readObject();

        } catch (Exception e) {
            students = new ArrayList<>();
        }
    }
}