//Author:Sakshi kulkarni
import java.util.Scanner;

public class StudentResultSystem {

    // Method to calculate percentage
    static double calculatePercentage(int totalMarks, int subjects) {
        return (double) totalMarks / subjects;
    }

    // Method to assign grade
    static char assignGrade(double percentage) {
        if (percentage >= 90)
            return 'A';
        else if (percentage >= 75)
            return 'B';
        else if (percentage >= 60)
            return 'C';
        else if (percentage >= 40)
            return 'D';
        else
            return 'F';
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char choice;

        do {
            System.out.println("\nEnter Student Name:");
            String name = sc.nextLine();

            int totalMarks = 0;
            int subjects = 5;

            for (int i = 1; i <= subjects; i++) {
                System.out.println("Enter marks for subject " + i + ":");
                int marks = sc.nextInt();

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                    i--;
                    continue;
                }
                totalMarks += marks;
            }

            double percentage = calculatePercentage(totalMarks, subjects);
            char grade = assignGrade(percentage);

            System.out.println("\n----- Result Summary -----");
            System.out.println("Student Name: " + name);
            System.out.println("Total Marks: " + totalMarks);
            System.out.println("Percentage: " + percentage + "%");

            switch (grade) {
                case 'A':
                    System.out.println("Grade: A (Excellent)");
                    break;
                case 'B':
                    System.out.println("Grade: B (Very Good)");
                    break;
                case 'C':
                    System.out.println("Grade: C (Good)");
                    break;
                case 'D':
                    System.out.println("Grade: D (Pass)");
                    break;
                default:
                    System.out.println("Grade: F (Fail)");
            }

            sc.nextLine(); // clear buffer
            System.out.println("\nDo you want to enter another student? (y/n)");
            choice = sc.nextLine().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        sc.close();
        System.out.println("Program Ended.");
    }
}
