import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Input: Get the number of subjects
        System.out.print("Enter the total number of subjects: ");
        int numSubjects = scanner.nextInt();

        // Array to store marks for each subject (optional, but good for keeping track)
        double[] marks = new double[numSubjects];
        double totalMarks = 0;

        // 2. Input: Take marks for each subject out of 100
        for (int i = 0; i < numSubjects; i++) {
            while (true) {
                System.out.print("Enter marks obtained in Subject " + (i + 1) + " (out of 100): ");
                double currentMarks = scanner.nextDouble();

                // Simple validation to ensure marks are realistic
                if (currentMarks >= 0 && currentMarks <= 100) {
                    marks[i] = currentMarks;
                    totalMarks += currentMarks; // Summing up the marks
                    break; 
                } else {
                    System.out.println("Invalid input! Marks should be between 0 and 100.");
                }
            }
        }

        // 3. Calculate average percentage
        double averagePercentage = totalMarks / numSubjects;

        // 4. Grade Calculation based on percentage
        char grade;
        if (averagePercentage >= 90) {
            grade = 'A';
        } else if (averagePercentage >= 80) {
            grade = 'B';
        } else if (averagePercentage >= 70) {
            grade = 'C';
        } else if (averagePercentage >= 60) {
            grade = 'D';
        } else if (averagePercentage >= 35) {
            grade = 'E';
        } else {
            grade = 'F'; // Fail
        }

        // 5. Display Results
        System.out.println("\n--- Final Results ---");
        System.out.println("Total Marks Obtained: " + totalMarks + " / " + (numSubjects * 100));
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Assigned Grade: " + grade);

        scanner.close();
    }
}