import java.util.Scanner;

class Que43 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int sum = 0, n = num;

        while (n > 0) {
            int digit = n % 10;   
            sum += digit;         
            n /= 10;             
        }

        System.out.println("Sum of digits of " + num + " = " + sum);
    }
}
