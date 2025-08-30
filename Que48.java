import java.util.Scanner;

class Que48 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        String grade;

        if (marks >= 90 && marks <= 100) {
            grade = "A+";
        } 
        else if (marks >= 80) {
            grade = "A";
        } 
        else if (marks >= 70) {
            grade = "A−";
        } 
        else if (marks >= 60) {
            grade = "B";
        } 
        else if (marks >= 50) {
            grade = "C";
        } 
        else if (marks >= 35) {
            grade = "D";
        } 
        else {
            grade = "F (Fail)";
        }

        System.out.println("Grade: " + grade);
    }
}
