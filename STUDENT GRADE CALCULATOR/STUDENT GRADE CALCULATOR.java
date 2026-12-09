import java.util.Scanner;

public class GradeCalculator {

    static final Scanner scanner = new Scanner(System.in);

    // Reads an integer within [min, max], re-prompting until valid.
    static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("That's not a valid number. Try again.");
            }
        }
    }

    // Assigns a grade based on the average percentage.
    static char calculateGrade(double average) {
        if (average >= 90) return 'A';
        else if (average >= 80) return 'B';
        else if (average >= 70) return 'C';
        else if (average >= 60) return 'D';
        else return 'F';
    }

    public static void main(String[] args) {
        System.out.println("=== Student Grade Calculator ===\n");

        // Step 1: Input
        int numSubjects = readInt("Enter the number of subjects: ", 1, 50);
        int[] marks = new int[numSubjects];

        for (int i = 0; i < numSubjects; i++) {
            marks[i] = readInt("Enter marks for subject " + (i + 1) + " (out of 100): ", 0, 100);
        }

        // Step 2: Calculate total marks
        int totalMarks = 0;
        for (int mark : marks) {
            totalMarks += mark;
        }

        // Step 3: Calculate average percentage
        double average = (double) totalMarks / numSubjects;

        // Step 4: Determine grade
        char grade = calculateGrade(average);

        // Step 5: Display results
        System.out.println("\n--- Results ---");
        System.out.println("Total Marks:        " + totalMarks + " / " + (numSubjects * 100));
        System.out.printf("Average Percentage: %.2f%%%n", average);
        System.out.println("Grade:              " + grade);

        scanner.close();
    }
}
