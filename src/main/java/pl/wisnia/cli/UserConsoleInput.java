package pl.wisnia.cli;

import java.util.Scanner;

public class UserConsoleInput {

    private static final Scanner scanner = new Scanner(System.in);

    public static String getUserName() {
        System.out.print("Username: ");
        return scanner.nextLine();
    }

    public static String getPassword() {
        System.out.print("Password: ");
        return scanner.nextLine();
    }

}
