
public class Phone {

	/*
	 * Variables: brand, battery, apps[] Two constructors (constructor overloading)
	 * Five methods - calculate battery usage, remaining battery, status, heaviest
	 * app and charging advice.
	 */

	String brand;
	int battery;
	App[] apps;

	/*
	 * Parameterized constructor Phone(String brand, int battery, App[] apps): sets
	 * all three values. • Overloaded constructor Phone(String brand, App[] apps):
	 * for a fully charged phone, so the battery starts at 100. It must call the
	 * first constructor using this(...).
	 */

	Phone(String brandNamePhone, App[] appsName) {
		this(brandNamePhone, 100, appsName);

	}

	Phone(String brandName, int batteryPercentage, App[] appsNamePhone) {
		brand = brandName;
		battery = batteryPercentage;
		apps = appsNamePhone;

	}

	// Methods .....

	// Returns the total battery used by all apps

	int getTotalUsage() {

		int totalUsage = 0;

		for (int i = 0; i < apps.length; i++) {
			totalUsage += apps[i].usage;

		}

		return totalUsage;
	}

	// Returns the battery left. It can never be less than 0

	int getRemainingBattery() {

		int remainingBattery = battery - getTotalUsage();

		if (remainingBattery < 0) {
			remainingBattery = 0;
		}

		return remainingBattery;
	}

	// Uses if-else to return "Good" (50% or more left), "Medium" (20% or more),
	// "Low" (more than 0%) or "Dead" (0%).

	String getStatus() {
		// String status;
		if (getRemainingBattery() >= 50) {
			return "Good";
		} else if (getRemainingBattery() >= 20) {
			return "Medium";
		} else if (getRemainingBattery() > 0) {
			return "Low";

		} else {
			return "Dead";
		}
	}

	// Returns the name of the app that used the most battery.

	// Uses the conditional operator to return "Charge now!" if less
	// than 20% is left, otherwise "No need to charge".

	String getAdvice() {

		if (getRemainingBattery() < 20) {

			return "Charge now!";

		} else {

			return "No need to charge";

		}

	}

}
