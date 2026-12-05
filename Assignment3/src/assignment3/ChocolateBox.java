package assignment3;

public class ChocolateBox {
	int chocolateInBox = 27;

	void fillingOutChocolateBox() {

		for (int i = 0; chocolateInBox <= 63; i++) {
			System.out.println("Chocolates in the box" + chocolateInBox);
			chocolateInBox += 5;

		}

	}
}
