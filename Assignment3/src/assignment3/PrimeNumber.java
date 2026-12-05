package assignment3;
//not working for 9, 15 or divisibles of 3

import java.util.Scanner;

public class PrimeNumber {

	int enteredNumber;
	Scanner sc = new Scanner(System.in);

	void checkPrimeNumber() {
		// Getting Input
		System.out.println("Please enter a positive Integer");
		enteredNumber = sc.nextInt();

		// verifying is the number is positive and greater than 1

		if (enteredNumber > 1) {

			for (int i = 2; i <= enteredNumber; i++) {

				// if else for prime or not prime
				if (enteredNumber % i == 0) {
					System.out.println(enteredNumber + " is not a prime Number");
					break;
				}

				else {
					System.out.println(enteredNumber + "is a prime Number");
					break;

				}

			}

		} else {
			System.out.println("Invalid Input");

		}

	}
}
