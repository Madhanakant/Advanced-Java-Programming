
abstract class Question {

    String questionText;
    final int maxMarks;

    Question(String questionText, int maxMarks) {
        this.questionText = questionText;
        this.maxMarks = maxMarks;
    }

    abstract void evaluateAnswer(String answer);

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }
}

class MCQ extends Question {

    String correctAnswer;

    MCQ(String questionText, int marks, String correctAnswer) {
        super(questionText, marks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    void evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct Answer! Marks: " + maxMarks);
        } else {
            System.out.println("Wrong Answer! Marks: 0");
        }
    }
}

class Descriptive extends Question {

    Descriptive(String questionText, int marks) {
        super(questionText, marks);
    }

void evaluateAnswer(String answer) {
        if (answer.trim().length() >= 20) {
            System.out.println("Answer submitted for evaluation.");
            System.out.println("Marks awarded after manual checking.");
        } else {
            System.out.println("Answer is too short.");
        }
    }
}

public class examManag{
    public static void main(String[] args) {

        MCQ m = new MCQ(
            "What is the capital of India?", 2, "Delhi"
        );

        Descriptive d = new Descriptive(
            "Explain Java inheritance.", 10
        );

        System.out.println("MCQ Question");
        m.displayQuestion();
        m.evaluateAnswer("Delhi");

        System.out.println("\nDescriptive Question");
        d.displayQuestion();
        d.evaluateAnswer("Inheritance allows one class to acquire another class properties.");
    }
}
