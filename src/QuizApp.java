import java.util.*;

public class QuizApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<QuizQuestion> questions = new ArrayList<>();

        questions.add(new QuizQuestion("What are Java loops?",
                new String[]{"Functions", "Control structures", "Classes", "Objects"}, 1));

        questions.add(new QuizQuestion("What is enhanced for-loop?",
                new String[]{"Loop using lambda", "Loop for arrays/collections", "Recursive loop", "None"}, 1));

        questions.add(new QuizQuestion("How do you handle multiple user inputs?",
                new String[]{"Use Scanner class", "Use BufferedReader", "Use FileReader", "Use PrintWriter"}, 0));

        questions.add(new QuizQuestion("How is a switch-case different from if-else?",
                new String[]{"Switch is faster", "Switch can only check equality", "If-else cannot be nested", "Switch only works with strings"}, 1));

        questions.add(new QuizQuestion("What are collections in Java?",
                new String[]{"Data structures", "Loops", "Methods", "Classes"}, 0));

        int score = 0;
        for (QuizQuestion q : questions) {
            q.displayQuestion();
            System.out.print("Your answer (1-4): ");
            int answer = scanner.nextInt();
            if (q.isCorrect(answer)) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong!\n");
            }
        }
        System.out.println("Your final score: " + score + "/" + questions.size());
        scanner.close();
    }
}
import java.util.*;

public class QuizApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<QuizQuestion> questions = new ArrayList<>();

        questions.add(new QuizQuestion("What are Java loops?",
                new String[]{"Functions", "Control structures", "Classes", "Objects"}, 1));

        questions.add(new QuizQuestion("What is enhanced for-loop?",
                new String[]{"Loop using lambda", "Loop for arrays/collections", "Recursive loop", "None"}, 1));

        questions.add(new QuizQuestion("How do you handle multiple user inputs?",
                new String[]{"Use Scanner class", "Use BufferedReader", "Use FileReader", "Use PrintWriter"}, 0));

        questions.add(new QuizQuestion("How is a switch-case different from if-else?",
                new String[]{"Switch is faster", "Switch can only check equality", "If-else cannot be nested", "Switch only works with strings"}, 1));

        questions.add(new QuizQuestion("What are collections in Java?",
                new String[]{"Data structures", "Loops", "Methods", "Classes"}, 0));

        int score = 0;
        for (QuizQuestion q : questions) {
            q.displayQuestion();
            System.out.print("Your answer (1-4): ");
            int answer = scanner.nextInt();
            if (q.isCorrect(answer)) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong!\n");
            }
        }
        System.out.println("Your final score: " + score + "/" + questions.size());
        scanner.close();
    }
}
