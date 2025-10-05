import java.util.*;

class Student {
    String name;
    ArrayList<Integer> grades = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    public double getAverage() {
        return grades.stream().mapToInt(Integer::intValue).average().orElse(0);
    }

    public int getHighest() {
        return grades.stream().max(Integer::compareTo).orElse(-1);
    }

    public int getLowest() {
        return grades.stream().min(Integer::compareTo).orElse(-1);
    }

    @Override
    public String toString() {
        return String.format("%s\nGrades: %s\nAvg: %.2f, High: %d, Low: %d\n", name, grades, getAverage(), getHighest(), getLowest());
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Student> students = new HashMap<>();
        
        while (true) {
            System.out.println("\n1. Add Student\n2. Add Grade\n3. Show Summary\n4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            if (choice == 1) {
                System.out.print("Enter student name: ");
                String name = sc.nextLine();
                students.putIfAbsent(name, new Student(name));
                System.out.println("Student added.");
            } 
            else if (choice == 2) {
                System.out.print("Enter student name: ");
                String name = sc.nextLine();
                Student student = students.get(name);
                if (student != null) {
                    System.out.print("Enter grade: ");
                    student.addGrade(sc.nextInt());
                    System.out.println("Grade added.");
                } else {
                    System.out.println("Student not found.");
                }
            } 
            else if (choice == 3) {
                students.forEach((name, student) -> System.out.println(student));
            } 
            else if (choice == 4) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
