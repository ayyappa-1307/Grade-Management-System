public class Student {
    String name;
    double[] marks;
    double average;
    char grade;

    public Student(String name, double[] marks) {
        this.name = name;
        this.marks = marks;
        calculateAverage();
        calculateGrade();
    }

    private void calculateAverage() {
        double sum = 0;
        for (double m : marks) sum += m;
        average = sum / marks.length;
    }

    private void calculateGrade() {
        if (average >= 80) grade = 'A';
        else if (average >= 70) grade = 'B';
        else if (average >= 60) grade = 'C';
        else if (average >= 50) grade = 'D';
        else grade = 'F';
    }
}

