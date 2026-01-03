package java_basis;

import java.util.Scanner;

public class loops {
	public static void main(String[] arg) {
		Scanner lp=new Scanner(System.in);
        int correctPin = 1234;
        int pin = 0;
        

        while (pin != correctPin) {
            System.out.print("Enter ATM PIN: ");
            pin = lp.nextInt();

                System.out.println("Wrong PIN. Try again.");
            
        }
        System.out.println("PIN accepted. Access granted.");
        lp.close();
	}
	
}
