package java_basis;

import java.util.Scanner;

public class pass_whi {

	public static void main(String[] args) {
		Scanner p = new Scanner(System.in);
        String password = "";

        while (password.length() < 8) {
            System.out.print("Enter password: ");
            password = p.nextLine();

            if (password.length() < 8) {
                System.out.println("Password too short");
            }
        }

        System.out.println("Password accepted");
        p.close();
	}

}
