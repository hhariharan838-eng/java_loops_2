package java_basis;

import java.util.Scanner;

public class validate_MP {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        char ch;

        do {
            System.out.print("Do you want to continue? (y/n): ");
            ch = sc.next().charAt(0);
        } while (ch == 'y');

        System.out.println("Stopped");
        sc.close();

	}

}
