package grades;

import java.util.Scanner;

public class Grades {

	Scanner sc = new Scanner(System.in);

	double[] marks = new double[7];
	double totalMarks;
	double averageMarks;
	double highestMarks = marks[0];;
	double lowestMarks = marks[0];
	int passStudents;
	int failStudents;
	double passPercent;
	char grade;

	// getting the input for marks

	void inputMarks() {

		for (int i = 0; i < marks.length; i++) {

			System.out.println("Please enter the marks for Student Number " + (i + 1));
			marks[i] = sc.nextDouble();

			// Calculating Total Marks and Average mARKS

			totalMarks += marks[i];
			averageMarks = totalMarks / marks.length;

			// Calculating Highest and Lowest Mark
			if (i == 0) {
				highestMarks = marks[i];
				lowestMarks = marks[i];
			}
			if (marks[i] > highestMarks) {

				highestMarks = marks[i];

			}
			if (marks[i] < lowestMarks) {
				lowestMarks = marks[i];

			}

			// Checking Class Grade

			if (averageMarks >= 80) {

				grade = 'A';

			} else if (averageMarks >= 60) {

				grade = 'B';

			} else {

				grade = 'C';
			}

		}

	}

	// Printing Marks, Total Marks, Average, Pass/Fail Students, Highest/Lowest
	// Marks, class percentage and Grade
	void printingMarks() {

		System.out.println(" =============== STUDENT REPORT ================ ");

		for (int i = 0; i < marks.length; i++) {

			if (marks[i] % 2 == 0) {
				if (marks[i] >= 50) {
					System.out.println("Student " + (i + 1) + " :" + marks[i] + " --> PASS ( Even)");
					passStudents++;

				} else {
					System.out.println("Student " + (i + 1) + " :" + marks[i] + " --> Fail ( Even)");
					failStudents++;

				}
			} else {
				if (marks[i] >= 50) {
					System.out.println("Student " + (i + 1) + " :" + marks[i] + " --> PASS ( Odd)");
					passStudents++;

				} else {
					System.out.println("Student " + (i + 1) + " :" + marks[i] + " --> Fail ( Odd)");
					failStudents++;
				}

			}
			// Calculating Class Percentage
			passPercent = (double) passStudents / marks.length * 100;

		}

		System.out.println("------------------------------------------- ");
		System.out.println("Total Marks : " + totalMarks);
		System.out.printf("Average Marks : %.2f%n", averageMarks);
		System.out.println("HighestMarks : " + highestMarks);
		System.out.println("Lowest Marks : " + lowestMarks);
		System.out.println("Total number of Passed Students: " + passStudents);
		System.out.println("Total number of Failed Students : " + failStudents);
		System.out.printf("Pass Percent : %.2f%n", passPercent);
		System.out.println("Class Grade : " + grade);

		System.out.println("========================================");

	}
}
