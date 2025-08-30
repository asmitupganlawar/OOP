import java.util.Scanner;

class GradeSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();

        String grade;

        switch (marks / 10) {
            case 10: // 100
            case 9:  // 90–99
            case 8:  // 80–89
                grade = "A";
                break;
            case 7:  // 70–79
                grade = "B";
                break;
            case 6:  // 60–69
            case 5:  // 50–59
                grade = "C";
                break;
            case 4:  // 40–49
                grade = "D";
                break;
            case 3:  // 30–39
            case 2:  // 20–29
                grade = "E";
                break;
            case 1:  // 10–19
            case 0:  // 0–9
                grade = "F";
                break;
            default:
                grade = "Invalid Marks!";
        }

        System.out.println("Grade: " + grade);
    }
}
