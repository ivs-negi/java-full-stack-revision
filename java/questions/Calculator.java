// Calculator

package inputOutput;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 1st Number: ");
        int num1 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter 2nd Number: ");
        int num2 = sc.nextInt();
        sc.nextLine();

        System.out.println("Choose any option: " +
                "1) Add " +
                "2) Subtract " +
                "3) Divide " +
                "4) Multiply");
        int option = sc.nextInt();
        sc.nextLine();

        System.out.println("******* Result ********");

        switch (option) {
            case 1: {
                System.out.println(num1 + num2);
                break;
            }

            case 2: {
                System.out.println(num1 - num2);
                break;
            }

            case 3: {
                System.out.println(num1 / num2);
                break;
            }

            case 4: {
                System.out.println(num1 * num2);
                break;
            }

            default: {
                System.out.println("Invalid Option");
                break;
            }
        }

        sc.close();

    }
}
