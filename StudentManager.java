// StudentManager.java
import java.io.*;
import java.util.*;

public class StudentManager {
    private List<Student> students = new ArrayList<>();
    private static final String FILE_NAME = "students.txt";

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("✅ Student added successfully!");
    }

    public void viewAll() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void searchStudent(int roll) {
        for (Student s : students) {
            if (s.getRollNo() == roll) {
                System.out.println("Found:\n" + s);
                return;
            }
        }
        System.out.println("❌ Student not found.");
    }

    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
            System.out.println("💾 Data saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    
        public void loadFromFile() {
        File f = new File(FILE_NAME);
        if (!f.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
        students = (ArrayList<Student>) ois.readObject();
        System.out.println("📁 Loaded " + students.size() + " records.");
        } catch (Exception e) {
        System.out.println("Error loading file: " + e.getMessage());
    }
}

}
