import java.util.Scanner;

public class quiz {
    private static int score = 0;
    private static int totalQuestions = 0;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       JAVA FUNDAMENTALS QUIZ GAME      ");
        System.out.println("========================================");
        System.out.println("Answer the following questions by entering the option number (1-4)");
        System.out.println();

        // Question 1
        askQuestion(
                "What is the default value of a boolean variable in Java?",
                new String[]{"true", "false", "null", "0"},
                2
        );

        // Question 2
        askQuestion(
                "Which keyword is used to create a class in Java?",
                new String[]{"function", "class", "method", "object"},
                2
        );

        // Question 3
        askQuestion(
                "What is the size of an int in Java?",
                new String[]{"16 bits", "32 bits", "64 bits", "8 bits"},
                2
        );

        // Question 4
        askQuestion(
                "Which method is the entry point of a Java application?",
                new String[]{"start()", "main()", "run()", "init()"},
                2
        );

        // Question 5
        askQuestion(
                "What does JVM stand for?",
                new String[]{"Java Virtual Method", "Java Visual Machine", "Java Virtual Machine", "Java Variable Method"},
                3
        );

        // Question 6
        askQuestion(
                "Which of these is NOT a primitive data type in Java?",
                new String[]{"int", "boolean", "String", "char"},
                3
        );

        // Question 7
        askQuestion(
                "What is the correct way to declare an array in Java?",
                new String[]{"int arr[] = new int[5];", "array int arr[5];", "int arr = new int[5];", "arr[] int = new int[5];"},
                1
        );

        // Question 8
        askQuestion(
                "Which operator is used to compare two values?",
                new String[]{"=", "==", "!=", "Both 2 and 3"},
                4
        );

        // Question 9
        askQuestion(
                "What is inheritance in Java?",
                new String[]{"Creating multiple classes", "A class acquiring properties of another class", "Deleting a class", "None of the above"},
                2
        );

        // Question 10
        askQuestion(
                "Which keyword is used to prevent method overriding?",
                new String[]{"static", "final", "abstract", "private"},
                2
        );

        // Display final results
        displayResults();

        scanner.close();
    }

    private static void askQuestion(String question, String[] options, int correctAnswer) {
        totalQuestions++;
        System.out.println("Question " + totalQuestions + ": " + question);

        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }

        System.out.print("\nYour answer: ");
        int userAnswer = getUserAnswer();

        if (userAnswer == correctAnswer) {
            System.out.println("✓ Correct!\n");
            score++;
        } else {
            System.out.println("✗ Wrong! The correct answer was: " + correctAnswer + ". " + options[correctAnswer - 1] + "\n");
        }

        System.out.println("----------------------------------------");
    }

    private static int getUserAnswer() {
        while (true) {
            try {
                int answer = scanner.nextInt();
                if (answer >= 1 && answer <= 4) {
                    return answer;
                } else {
                    System.out.print("Please enter a number between 1 and 4: ");
                }
            } catch (Exception e) {
                System.out.print("Invalid input! Please enter a number (1-4): ");
                scanner.next(); // Clear invalid input
            }
        }
    }

    private static void displayResults() {
        System.out.println("\n========================================");
        System.out.println("            QUIZ COMPLETED!               ");
        System.out.println("========================================");
        System.out.println("Your Score: " + score + "/" + totalQuestions);

        double percentage = (score * 100.0) / totalQuestions;
        System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");

        System.out.println("\nPerformance: ");
        if (percentage >= 90) {
            System.out.println("🏆 Excellent! You're a Java expert!");
        } else if (percentage >= 70) {
            System.out.println("👍 Great job! You have a solid understanding!");
        } else if (percentage >= 50) {
            System.out.println("📚 Good effort! Keep practicing!");
        } else {
            System.out.println("💪 Keep learning! Review the fundamentals!");
        }

        System.out.println("========================================");
    }
}