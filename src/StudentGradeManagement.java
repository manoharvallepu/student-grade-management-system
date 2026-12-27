
public class StudentGradeManagement {

    private final String[] students = {
        "Student 1", "Student 2", "Student 3",
        "Student 4", "Student 5"
    };

    private final String[] subjects = {
        "Computer Science", "Mathematics", "Database Systems"
    };

    private final int[][] grades = {
        {90, 85, 92},
        {78, 88, 81},
        {95, 91, 89},
        {82, 76, 85},
        {88, 94, 90}
    };

    // Calculate grade points
    public static double gradePoint(int grade) {
        if (grade >= 90) return 4.0;
        if (grade >= 80) return 3.0;
        if (grade >= 70) return 2.0;
        if (grade >= 60) return 1.0;
        return 0.0;
    }

    // Display student grades and GPA
    public void displayStudentReport() {
        System.out.println("=== STUDENT GRADE REPORT ===");

        for (int i = 0; i < students.length; i++) {
            double totalPoints = 0;

            System.out.println("\n" + students[i]);

            for (int j = 0; j < subjects.length; j++) {
                System.out.println(
                    subjects[j] + ": " + grades[i][j]
                );

                totalPoints += gradePoint(grades[i][j]);
            }

            double gpa = totalPoints / subjects.length;
            System.out.printf("GPA: %.2f%n", gpa);
        }
    }

    // Calculate class averages and highest grades
    public void displayClassReport() {
        System.out.println("\n=== CLASS PERFORMANCE REPORT ===");

        for (int j = 0; j < subjects.length; j++) {
            int total = 0;
            int highest = grades[0][j];

            for (int i = 0; i < students.length; i++) {
                total += grades[i][j];

                if (grades[i][j] > highest) {
                    highest = grades[i][j];
                }
            }

            double average = (double) total / students.length;

            System.out.println("\nSubject: " + subjects[j]);
            System.out.printf("Class Average: %.2f%n", average);
            System.out.println("Highest Grade: " + highest);
        }
    }

    // Main method
    public static void main(String[] args) {
        StudentGradeManagement system =
            new StudentGradeManagement();

        system.displayStudentReport();
        system.displayClassReport();
    }
}
