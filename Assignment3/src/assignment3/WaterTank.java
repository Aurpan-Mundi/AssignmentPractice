package assignment3;

/*
 * how will this overflow ?
 */
public class WaterTank {
	int bucket = 10;

	void fillingWaterTank() {

		for (int i = 0; bucket <= 100; i++) {

			System.out.println("WaterTank at capicity - " + bucket);
			bucket += 10;
		}

	}

}
