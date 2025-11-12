// Student.java
import java.io.Serializable;

public class Student implements Serializable {
    private int rollNo;
    private String name;
    private double marks1, marks2, marks3;

    public Student(int rollNo, String name, double marks1, double marks2, double marks3) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public double getMarks1() { return marks1; }
    public double getMarks2() { return marks2; }
    public double getMarks3() { return marks3; }

    public double getTotal() {
        return marks1 + marks2 + marks3;
    }

    public double getAverage() {
        return getTotal() / 3.0;
    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 85) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 50) return "C";
        else return "F";
    }

    @Override
    public String toString() {
        return String.format("%d | %s | %.1f | %.1f | %.1f | Total: %.1f | Avg: %.1f | Grade: %s",
                rollNo, name, marks1, marks2, marks3, getTotal(), getAverage(), getGrade());
    }
}
