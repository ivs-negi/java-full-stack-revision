package inputOutput;

import java.util.Scanner;

public class DiscountEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter you age: ");
        int age = sc.nextInt();
        sc.nextLine();

        if (age < 18) {
            System.out.println("Are you a student? (Y/N)");
            String answer = sc.nextLine();

            if (answer.equalsIgnoreCase("Y")) {
                System.out.println("Eligible Discount: 50%");
            } else {
                System.out.println("No Eligible Discount.");
            }
        } else {
            System.out.println("No Eligible Discount.");
        }

        sc.close();
    }
}
