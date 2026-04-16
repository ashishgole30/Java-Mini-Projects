// VOTING PROGRAM

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int choice;

        Scanner scanner = new Scanner(System.in);

        System.out.println(" **** 2030 ELECTIONS **** ");
        System.out.println("1. Check Canditates");
        System.out.println("2. Cast Your Vote ");
        System.out.println("3. View Result");
        System.out.println("***************************");

        System.out.print("Enter Your Choice: ");
        choice = scanner.nextInt();

        if (choice == 1) {

        } else if (choice == 2) {

        } else if (choice == 3) {

        } else {
            System.out.println(" INVALID OPTION");
        }

        scanner.close();

    }
}