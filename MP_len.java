package java_basis;

import java.util.Scanner;

public class MP_len {

	public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        String mobile;

		        do {
		            System.out.print("Enter 10-digit mobile number: ");
		            mobile = sc.nextLine();
		        } while (mobile.length() != 10);

		        System.out.println("Valid mobile number");
		    }
	}
