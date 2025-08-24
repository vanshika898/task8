import java.util.*;

class Question {
    String questionText;
    String[] options;
    int correctAnswer; // index of correct option (0-based)

    Question(String questionText, String[] options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        List<Question> quiz = new ArrayList<>();
       quiz.add(new Question("Which keyword is used to inherit a class in Java?",
        new String[]{"1. this", "2. super", "3. extends", "4. implements"}, 2));

quiz.add(new Question("Which of these is not a Java feature?",
        new String[]{"1. Object-Oriented", "2. Portable", "3. Dynamic", "4. Pointer Arithmetic"}, 3));

quiz.add(new Question("Which package contains the Random class?",
        new String[]{"1. java.util", "2. java.lang", "3. java.io", "4. java.math"}, 0));

quiz.add(new Question("Which method is the entry point of a Java program?",
        new String[]{"1. start()", "2. run()", "3. main()", "4. init()"}, 2));

quiz.add(new Question("Which of these is a marker interface in Java?",
        new String[]{"1. Runnable", "2. Serializable", "3. Comparable", "4. Cloneable"}, 1));

quiz.add(new Question("Which collection class allows you to grow or shrink its size and provides indexed access?",
        new String[]{"1. Array", "2. ArrayList", "3. HashSet", "4. LinkedList"}, 1));

quiz.add(new Question("Which exception is thrown when an array is accessed with an illegal index?",
        new String[]{"1. NullPointerException", "2. ArrayIndexOutOfBoundsException", "3. ClassNotFoundException", "4. IOException"}, 1));

quiz.add(new Question("Which keyword is used to prevent inheritance of a class?",
        new String[]{"1. final", "2. static", "3. constant", "4. abstract"}, 0));

        int score = 0;

       
        for (int i = 0; i < quiz.size(); i++) {
            Question q = quiz.get(i);
            System.out.println("\nQ" + (i + 1) + ": " + q.questionText);
            for (String opt : q.options) {
                System.out.println(opt);
            }
            System.out.print("Enter your answer (1-4): ");
            int answer = sc.nextInt() - 1; 

            if (answer == q.correctAnswer) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer is: " + q.options[q.correctAnswer]);
            }
        }

        
        System.out.println("\n===== Quiz Over =====");
        System.out.println("Your Score: " + score + "/" + quiz.size());

        sc.close();
    }
}
