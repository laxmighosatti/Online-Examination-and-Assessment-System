
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OnlineExam {

    public static List<ExamQuestion> getQuestions() {

        List<ExamQuestion> questions = new ArrayList<>();

        questions.add(new ExamQuestion(
            1, "Computer Fundamentals",
            "What does CPU stand for?",
            "Central Processing Unit",
            "Computer Personal Unit",
            "Central Program Utility",
            "Control Processing User",
            "A"
        ));

        questions.add(new ExamQuestion(
            2, "Computer Fundamentals",
            "Which is the brain of the computer?",
            "Monitor", "Keyboard", "CPU", "Mouse",
            "C"
        ));

        questions.add(new ExamQuestion(
            3, "Computer Fundamentals",
            "Which device is used to type text?",
            "Monitor", "Keyboard", "Printer", "Speaker",
            "B"
        ));

        questions.add(new ExamQuestion(
            4, "Computer Fundamentals",
            "Which of these is an output device?",
            "Mouse", "Keyboard", "Scanner", "Monitor",
            "D"
        ));

        questions.add(new ExamQuestion(
            5, "Computer Fundamentals",
            "What does RAM stand for?",
            "Read Access Memory",
            "Random Access Memory",
            "Run Access Memory",
            "Real Application Memory",
            "B"
        ));

        return questions;
    }

    public static int calculateScore(Map<String, String> answers) {

        List<ExamQuestion> questions = getQuestions();
        int score = 0;

        for (int i = 0; i < questions.size(); i++) {

            String questionKey = "q" + (i + 1);
            String studentAnswer = answers.get(questionKey);

            if (studentAnswer != null &&
                studentAnswer.equalsIgnoreCase(
                    questions.get(i).getCorrectAnswer())) {

                score++;
            }
        }

        return score;
    }

    public static int getTotalQuestions() {
        return getQuestions().size();
    }
}
