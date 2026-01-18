import java.util.Scanner;

public class GradesCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        if (numStudents <= 0) {
            System.out.println("Number of students should be positive.");
            return;
        }
        int[] grades = new int[numStudents];
        for (int i = 0; i < numStudents; i++) {
            while (true) {
                System.out.print("Enter grade for student " + (i+1) + ": ");
                int grade = scanner.nextInt();
                if (grade >= 0 && grade <= 100) {
                    grades[i] = grade;
                    break;
                } else {
                    System.out.println("Invalid grade. Try again.");
                }
            }
        }
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        double average = (double) sum / numStudents;
        System.out.println("Average: " + average);
    }
}