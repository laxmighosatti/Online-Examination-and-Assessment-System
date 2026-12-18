
public class CalculateMark {

    private int totalQuestions;
    private int correctAnswers;
    private int totalMarks;
    private double percentage;
    private String grade;
    private String status;

    public CalculateMark(int correctAnswers, int totalQuestions) {

        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;

        this.totalMarks = totalQuestions;

        if (totalQuestions <= 0 || correctAnswers < 0
                || correctAnswers > totalQuestions) {
            throw new IllegalArgumentException("Invalid exam marks");
        }

        this.percentage =
                (correctAnswers * 100.0) / totalQuestions;

        calculateGrade();
    }

    private void calculateGrade() {

        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 40) {
            grade = "D";
        } else {
            grade = "F";
        }

        status = percentage >= 40 ? "PASS" : "FAIL";
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getTotalMarks() {
        return totalMarks;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getGrade() {
        return grade;
    }

    public String getStatus() {
        return status;
    }
}
