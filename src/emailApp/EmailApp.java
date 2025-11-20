package emailApp;

import java.util.Scanner;

public class EmailApp {
    public static void main(String[] args) {

        System.out.println("Welcome to AeroX\uD83D\uDEE6");
        System.out.println(" ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your First Name: ");
        String firstName = sc.nextLine();
        System.out.print("Enter your Last Name: ");
        String lastName = sc.nextLine();

        Email em1 = new Email(firstName,lastName);
        System.out.println(em1.showInformation());

    }
}
