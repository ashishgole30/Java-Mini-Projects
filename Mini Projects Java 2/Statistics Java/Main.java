import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // IM NOT AT THAT LEVEL YET BUT WE WILL BE BACK
        // STARISTICS PROGRAM
        Scanner scanner = new Scanner(System.in);

        int numberOfStudents;
        int entermarks;
        int result;
        int choice;

        System.out.println("********* WELCOME TO STATISTICS PROGRAM *********");

        System.out.print("Enter Number Of Students: ");
        numberOfStudents = scanner.nextInt();

        for (int i = 0; i < numberOfStudents; i++) {

            System.out.print("Enter Marks Of Students: ");

            entermarks = scanner.nextInt();
        }

        System.out.println("1. Check Which Student Scored The Highest Marks Of The Class");
        System.out.println("2. Check Which Student Scored The Lowest Marks OF The Class");
        System.out.println("3. Check The Average Marks Of The Class");
        System.out.println("4. Check The Mode Of The Marks");
        System.out.println("5. Check Passing Rate");
        System.out.println("6. Check Failure Rate");

        System.out.print("Enter Your Choice: ");
        choice = scanner.nextInt();

        if (choice == 1) {

            System.out.println("The Highest Marks Of The Class Are: " + result);

        } else if (choice == 2) {

            System.out.println("The Lowest Marks Of The Class Are: " + result);

        } else if (choice == 3) {

            System.out.println("The Average Marks Of The Class Are: " + result);
        }

        else if (choice == 4) {

            System.out.println("The Mode Of The Marks Is: " + result);
        }

        else if (choice == 5) {

            System.out.println("The Passing Rate Of The Class Is: " + result);
        }

        else if (choice == 6) {

            System.out.println("The Failure Rate Of The Class Is: " + result);
        }

        else {
            System.out.println("OOPS! INVALID CHOICE");

        }

        scanner.close();

    }

}
