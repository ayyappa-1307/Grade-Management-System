import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GradeManager {

    ArrayList<Student> students = new ArrayList<>();
    static final String[] SUBJECTS =
            {"Mathematics", "Science", "English", "History", "Computer"};

    public void addStudent(Student s) {
        students.add(s);
    }

    public void displayAllStudents() {
        System.out.println("\n=== ALL STUDENTS ===");
        System.out.printf("%-20s", "Student Name");
        for (String sub : SUBJECTS)
            System.out.printf("%-12s", sub);
        System.out.printf("%-10s\n", "Average");
        System.out.println("-".repeat(100));

        for (Student s : students) {
            System.out.printf("%-20s", s.name);
            for (double m : s.marks)
                System.out.printf("%-12.2f", m);
            System.out.printf("%-10.2f\n", s.average);
        }
    }

    public void showAverages() {
        System.out.println("\n=== STUDENT AVERAGES ===");
        for (Student s : students) {
            System.out.printf("%-15s : Average = %.2f, Grade = %c\n",
                    s.name, s.average, s.grade);
        }
    }

    public void generateReport() {
        System.out.println("\n=== PERFORMANCE REPORT ===");
        System.out.println("Total Students: " + students.size());

        // Subject averages
        System.out.println("\n📊 SUBJECT AVERAGES:");
        for (int i = 0; i < SUBJECTS.length; i++) {
            double sum = 0;
            for (Student s : students)
                sum += s.marks[i];
            System.out.printf("• %-10s: %.2f\n",
                    SUBJECTS[i], sum / students.size());
        }

        // Top performers
        Collections.sort(students,
                Comparator.comparingDouble(s -> -s.average));

        System.out.println("\n🏆 TOP PERFORMERS:");
        int rank = 1;
        for (Student s : students) {
            System.out.printf("%d. %s - Average: %.2f\n",
                    rank++, s.name, s.average);
        }

        // Grade distribution
        int[] gradeCount = new int[5];
        for (Student s : students) {
            switch (s.grade) {
                case 'A' -> gradeCount[0]++;
                case 'B' -> gradeCount[1]++;
                case 'C' -> gradeCount[2]++;
                case 'D' -> gradeCount[3]++;
                case 'F' -> gradeCount[4]++;
            }
        }

        System.out.println("\n📈 GRADE DISTRIBUTION:");
        System.out.println("• A Grade: " + gradeCount[0] + " students");
        System.out.println("• B Grade: " + gradeCount[1] + " students");
        System.out.println("• C Grade: " + gradeCount[2] + " students");
        System.out.println("• D Grade: " + gradeCount[3] + " students");
        System.out.println("• F Grade: " + gradeCount[4] + " students");
    }
}

