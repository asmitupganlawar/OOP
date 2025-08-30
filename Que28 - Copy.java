import java.util.Scanner;

class Que28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter traffic light color (Red/Green/Yellow): ");
        String color = sc.next().toLowerCase(); // convert to lowercase to handle case-insensitivity

        switch(color) {
            case "red":
                System.out.println("Stop! Wait until the light changes.");
                break;
            case "green":
                System.out.println("Go! You can move now.");
                break;
            case "yellow":
                System.out.println("Slow down! Be ready to stop.");
                break;
            default:
                System.out.println("Invalid color entered.");
        }


    }
}
