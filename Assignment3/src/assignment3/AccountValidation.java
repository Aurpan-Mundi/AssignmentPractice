package assignment3;

import java.util.Scanner;

public class AccountValidation {

	Scanner sc = new Scanner(System.in);

	String userId = "pivotAdmin";
	String password = "Admin123";
	String enteredUserId;
	String enteredPassword;
	int attempts = 0;

	void validatingLogInInfo() {

		for (int LogInattempts = 1; LogInattempts <= 3; LogInattempts++) {

			System.out.println("Please enter the User ID");
			enteredUserId = sc.next();

			System.out.println("Please enter the Password");
			enteredPassword = sc.next();

			if (userId.equals(enteredUserId) & password.equals(enteredPassword)) {
				System.out.println("You are logged in to the application");
				break;
			}

			else {
				System.out.println("Incorrect User id or password.Try again");

				if (LogInattempts == 3) {
					System.out.println("Account locked");
				}

			}

		}

	}
}
