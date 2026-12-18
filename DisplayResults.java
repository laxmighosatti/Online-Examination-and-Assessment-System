
public class DisplayResults {

    public static void displayResult(
            String studentName,
            String subject,
            CalculateMark marks) {

        System.out.println("\n================================");
        System.out.println("       EXAMINATION RESULT       ");
        System.out.println("================================");

        System.out.println("Student Name     : " + studentName);
        System.out.println("Subject          : " + subject);
        System.out.println("--------------------------------");

        System.out.println("Total Questions  : "
                + marks.getTotalQuestions());

        System.out.println("Correct Answers  : "
                + marks.getCorrectAnswers());

        System.out.println("Total Marks      : "
                + marks.getTotalMarks());

        System.out.printf("Percentage       : %.2f%%%n",
                marks.getPercentage());

        System.out.println("Grade            : "
                + marks.getGrade());

        System.out.println("Status           : "
                + marks.getStatus());

        System.out.println("================================");
        System.out.println("       THANK YOU!");
        System.out.println("================================");
    }
}
