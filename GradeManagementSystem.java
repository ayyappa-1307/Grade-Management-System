import java.util.Scanner;

public class GradeManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GradeManager manager = new GradeManager();

        while (true) {
            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Find Top Performers");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.println("\n=== ADD STUDENT MARKS ===");
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    double[] marks = new double[5];
                    System.out.println("\nEnter marks for 5 subjects (out of 100):");

                    for (int i = 0; i < 5; i++) {
                        while (true) {
                            System.out.print(
                                    GradeManager.SUBJECTS[i] + ": ");
                            double m = sc.nextDouble();
                            if (m >= 0 && m <= 100) {
                                marks[i] = m;
                                break;
                            }
                            System.out.println("Invalid! Enter 0–100.");
                        }
                    }
                    manager.addStudent(new Student(name, marks));
                    System.out.println("✅ Student marks added successfully!");
                }

                case 2 -> manager.displayAllStudents();

                case 3 -> manager.showAverages();

                case 5 -> manager.generateReport();

                case 6 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
