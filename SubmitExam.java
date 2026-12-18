import java.util.Scanner;

public class SubmitExam {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String studentName;
        String confirm;

        System.out.println("================================");
        System.out.println("        SUBMIT EXAM");
        System.out.println("================================");

        System.out.print("Enter Student Name: ");
        studentName = sc.nextLine();

        System.out.println("\nStudent Name: " + studentName);

        System.out.print("Are you sure you want to submit? (yes/no): ");
        confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {

            System.out.println("\nExam Submitted Successfully!");
            System.out.println("Thank you for attending the exam.");

        } else {

            System.out.println("\nExam Submission Cancelled!");

        }

        sc.close();
    }
}
