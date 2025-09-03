import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.println("Welcome to the Quiz Game!");
        System.out.println("-------------------------");

        // Question 1
        System.out.println("Q1. What is the capital of France?");
        System.out.println("a) Berlin");
        System.out.println("b) Madrid");
        System.out.println("c) Paris");
        System.out.println("d) Rome");
        System.out.print("Your answer: ");
        char ans1 = sc.next().charAt(0);
        if (ans1 == 'c' || ans1 == 'C') {
            score++;
        }

        // Question 2
        System.out.println("\nQ2. Which language is used for Android development?");
        System.out.println("a) Python");
        System.out.println("b) Java");
        System.out.println("c) C++");
        System.out.println("d) Swift");
        System.out.print("Your answer: ");
        char ans2 = sc.next().charAt(0);
        if (ans2 == 'b' || ans2 == 'B') {
            score++;
        }

        // Question 3
        System.out.println("\nQ3. Which planet is known as the Red Planet?");
        System.out.println("a) Earth");
        System.out.println("b) Mars");
        System.out.println("c) Venus");
        System.out.println("d) Jupiter");
        System.out.print("Your answer: ");
        char ans3 = sc.next().charAt(0);
        if (ans3 == 'b' || ans3 == 'B') {
            score++;
        }

        // Final score
        System.out.println("\nYour final score: " + score + "/3");

        sc.close();
    }
}
