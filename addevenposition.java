package OOPS;
import java.util.Scanner;

public class addevenposition {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int temp = n;
        int count = 0;

        // Count the number of digits
        while (temp > 0) {
            temp /= 10;
            count++;
        }

        int position = count;
        int sum = 0;

        // Traverse digits from right to left
        while (n > 0) {
            int digit = n % 10;
            if (position % 2 == 0) {
                sum += digit;
            }
            n /= 10;
            position--;
        }

        System.out.println("Sum of digits at even positions: " + sum);
    }
}
